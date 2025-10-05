package com.lychee.controller.admin;

import com.lychee.result.Result;
import com.lychee.service.business.admin.AdminPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/post")
@RequiredArgsConstructor
public class AdminPostController {

    private final AdminPostService adminPostService;

    // 删除帖子
    @PreAuthorize("hasAnyAuthority('post:delete:board', 'post:delete:any')")
    @DeleteMapping("/delete/{postId}")
    public ResponseEntity<Result> deletePost(
            @PathVariable("postId") Long postId
    ){
        return adminPostService.deletePost(postId);
    }
}
