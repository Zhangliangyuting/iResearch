package com.lychee.service.business.post;

import com.lychee.dto.comment.CommonContentDTO;
import com.lychee.dto.post.NewDiscussPostDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface PostService {

    ResponseEntity<Result> getPostDetail(Long postId, Long currentPage, Integer pageSize, Boolean isAsc);

    ResponseEntity<Result> publishPost(NewDiscussPostDTO newDiscussPostDTO);

    ResponseEntity<Result> deletePost(Long postId);

    ResponseEntity<Result> updatePost(CommonContentDTO commonContentDTO);

    ResponseEntity<Result> getPosts(Long userId, Long boardId, Integer currentPage, Integer pageSize, Integer orderMode);

    ResponseEntity<Result> changePostType(Long postId, Integer type);

    ResponseEntity<Result> searchPost(String keyword, Integer currentPage, Integer pageSize);
}
