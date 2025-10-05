package com.lychee.service.business.comment;

import com.lychee.dto.comment.CommentToCommentDTO;
import com.lychee.dto.comment.CommentToPostDTO;
import com.lychee.dto.comment.CommonContentDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface CommentBusinessService {

    ResponseEntity<Result> addCommentToPost(CommentToPostDTO commentToPostDTO);

    ResponseEntity<Result> addCommentToComment(CommentToCommentDTO commentToCommentDTO);

    ResponseEntity<Result> deleteComment(Long commentId);

    ResponseEntity<Result> updateComment(CommonContentDTO commonContentDTO);

    ResponseEntity<Result> getCommentLocation(Long commentId);

}
