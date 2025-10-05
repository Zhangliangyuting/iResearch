package com.lychee.service.business.admin.impl;

import com.lychee.domain.comment.Comment;
import com.lychee.domain.post.DiscussPost;
import com.lychee.enums.EntityTypeEnum;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.exception.BusinessException;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.security.LoginUser;
import com.lychee.service.business.admin.AdminCommentService;
import com.lychee.service.data.permission.BoardPosterService;
import com.lychee.service.data.comment.CommentService;
import com.lychee.service.data.post.DiscussPostService;
import com.lychee.service.handler.EventHandler;
import com.lychee.util.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminCommentServiceImpl implements AdminCommentService {

    private final CommentService commentService;
    private final DiscussPostService discussPostService;
    private final BoardPosterService boardPosterService;
    private final EventHandler eventHandler;

    @Override
    public ResponseEntity<Result> getCommentList(Long boardId, Long currentPage, Integer pageSize, Boolean isAsc) {

        LoginUser loginuser = SecurityUtils.getLoginUser();
        if (loginuser == null)
            throw new BusinessException(ResultCodeEnum.USER_NOT_LOGIN);
        if (boardId == 0L && loginuser.hasAuthority("comment:info:board"))
            throw new BusinessException(ResultCodeEnum.NO_PERMISSION);
        List<Long> postIdsInBoard = discussPostService.getDiscussPostIdsByBoardId(boardId);
        List<Comment> comments = commentService.findCommentListByPostIds(postIdsInBoard, currentPage, pageSize, isAsc);
        return ResultResponse.success(comments);
    }

    @Override
    public ResponseEntity<Result> deleteComment(Long commentId) {

        LoginUser loginuser = SecurityUtils.getLoginUser();
        Comment comment = commentService.findCommentById(commentId);
        if (comment == null)
            throw new BusinessException(ResultCodeEnum.COMMENT_NOT_FOUND);
        if (loginuser == null)
            throw new BusinessException(ResultCodeEnum.USER_NOT_LOGIN);
        if (loginuser.hasAuthority("comment:delete:board") && !loginuser.hasAuthority("comment:delete:any")){
            DiscussPost post = discussPostService.getDiscussPostById(comment.getPostId());
            List<Long> userBoardIds = boardPosterService.getBoardIdsByUserId(loginuser.getId());
            if (!userBoardIds.contains(post.getBoardId()))
                throw new BusinessException(ResultCodeEnum.NO_PERMISSION);
        }
        commentService.deleteComment(commentId);
        // 通知用户评论被删除事件
        eventHandler.handleExpChange(comment.getUserId(), EntityTypeEnum.COMMENT, commentId, -1);
        // 通知用户评论被删除事件
        eventHandler.notifyDelete(comment.getUserId(), Comment.class, comment);
        return ResultResponse.success(null);
    }
}
