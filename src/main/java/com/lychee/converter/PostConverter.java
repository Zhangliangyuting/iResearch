package com.lychee.converter;

import com.lychee.domain.comment.Comment;
import com.lychee.domain.post.DiscussPost;
import com.lychee.vo.comment.CommentVO;
import com.lychee.vo.post.PostDetailVO;
import com.lychee.vo.post.SimpleDiscussPostVO;
import com.lychee.vo.title.SimpleTitleVO;
import com.lychee.vo.user.SimpleUserVO;

import java.util.List;

public class PostConverter {

    public static PostDetailVO toPostDetailVO(DiscussPost discussPost,
                                              SimpleUserVO auther,
                                              List<CommentVO> replies,
                                              Integer likeCount,
                                              Boolean isLike,
                                              SimpleTitleVO authorTitle) {

        PostDetailVO vo = new PostDetailVO();
        vo.setId(discussPost.getId());
        vo.setTitle(discussPost.getTitle());
        vo.setContent(discussPost.getContent());
        vo.setCreateTime(discussPost.getCreateTime());
        vo.setAuthor(auther);
        vo.setReplies(replies);
        vo.setLikeCount(likeCount);
        vo.setIsLike(isLike);
        vo.setType(discussPost.getType());
        vo.setAuthorTitle(authorTitle);
        return vo;
    }

    public static PostDetailVO toPostDetailVO(Comment comment,
                                              SimpleUserVO auther,
                                              List<CommentVO> replies,
                                              Integer likeCount,
                                              Boolean isLike,
                                              SimpleTitleVO authorTitle) {

        PostDetailVO vo = new PostDetailVO();
        vo.setId(comment.getId());
        vo.setTitle(null);
        vo.setContent(comment.getContent());
        vo.setCreateTime(comment.getCreateTime());
        vo.setAuthor(auther);
        vo.setReplies(replies);
        vo.setLikeCount(likeCount);
        vo.setIsLike(isLike);
        vo.setAuthorTitle(authorTitle);
        return vo;
    }

    public static SimpleDiscussPostVO toSimpleDiscussPostVO(DiscussPost discussPost) {
        SimpleDiscussPostVO vo = new SimpleDiscussPostVO();
        vo.setId(discussPost.getId());
        vo.setTitle(discussPost.getTitle());
        vo.setType(discussPost.getType());
        vo.setStatus(discussPost.getStatus().getValue());
        vo.setCreateTime(discussPost.getCreateTime());
        vo.setScore(discussPost.getScore());
        vo.setBoardId(discussPost.getBoardId());
        vo.setContent(discussPost.getContent());
        return vo;
    }
}
