package com.lychee.service.business.like;

import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface LikeService {

    ResponseEntity<Result> likePost(Long postId);

    ResponseEntity<Result> likeComment(Long commentId);

    Integer countLikePost(Long postId);

    Integer countLikeComment(Long commentId);

    Integer countUserGetLikes(Long userId);

    Boolean checkLikePost(Long postId);

    Boolean checkLikeComment(Long commentId);
}
