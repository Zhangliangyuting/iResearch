package com.lychee.service.business.admin;

import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface AdminCommentService {

    ResponseEntity<Result> getCommentList(Long boardId, Long currentPage, Integer pageSize, Boolean isAsc);

    ResponseEntity<Result> deleteComment(Long commentId);
}
