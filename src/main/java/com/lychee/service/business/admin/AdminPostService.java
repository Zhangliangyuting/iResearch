package com.lychee.service.business.admin;

import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface AdminPostService {


    ResponseEntity<Result> deletePost(Long postId);
}
