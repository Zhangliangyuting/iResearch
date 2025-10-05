package com.lychee.service.business.admin.impl;

import com.lychee.domain.post.DiscussPost;
import com.lychee.enums.EntityTypeEnum;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.exception.BusinessException;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.security.LoginUser;
import com.lychee.service.business.admin.AdminPostService;
import com.lychee.service.data.permission.BoardPosterService;
import com.lychee.service.data.post.DiscussPostService;
import com.lychee.service.handler.EventHandler;
import com.lychee.util.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminPostServiceImpl implements AdminPostService {

    private final DiscussPostService discussPostService;
    private final BoardPosterService boardPosterService;
    private final EventHandler eventHandler;

    @Override
    public ResponseEntity<Result> deletePost(Long postId) {

        LoginUser loginUser = SecurityUtils.getLoginUser();
        if (loginUser == null)
            throw new BusinessException(ResultCodeEnum.USER_NOT_AUTHORIZED);
        DiscussPost post = discussPostService.getDiscussPostById(postId);
        if (!loginUser.hasAuthority("post:delete:any")) {
            List<Long> userBoardIds = boardPosterService.getBoardIdsByUserId(loginUser.getId());
            System.out.println("delete PostID = " + postId);
            System.out.println("userBoardIds = " + userBoardIds);
            if (!userBoardIds.contains(post.getBoardId()))
                throw new BusinessException(ResultCodeEnum.USER_NOT_AUTHORIZED);
        }
        discussPostService.deleteDiscussPost(postId);

        // 通知用户帖子被删除事件
        eventHandler.notifyDelete(post.getUserId(), DiscussPost.class, post);
        // 扣除用户经验值
        eventHandler.handleExpChange(post.getUserId(), EntityTypeEnum.POST, postId, -3);
        return ResultResponse.success(null);
    }
}
