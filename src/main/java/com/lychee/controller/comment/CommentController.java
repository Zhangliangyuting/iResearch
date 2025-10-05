package com.lychee.controller.comment;

import com.lychee.dto.comment.CommentToCommentDTO;
import com.lychee.dto.comment.CommentToPostDTO;
import com.lychee.dto.comment.CommonContentDTO;
import com.lychee.result.Result;
import com.lychee.service.business.comment.CommentBusinessService;
import com.lychee.validation.ValidationGroups;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentBusinessService commentBusinessService;


    @PreAuthorize("hasAnyAuthority('comment:publish:topost')")
    @PostMapping("/topost")
    public ResponseEntity<Result> addCommentToPost(
            @Validated @RequestBody CommentToPostDTO commentToPostDTO){

        System.out.println("addCommentToPost: " + commentToPostDTO);
        return commentBusinessService.addCommentToPost(commentToPostDTO);
    }

    @PreAuthorize("hasAnyAuthority('comment:publish:tocomment')")
    @PostMapping("/tocomment")
    public ResponseEntity<Result> addCommentToComment(
            @Validated @RequestBody CommentToCommentDTO commentToCommentDTO){

        System.out.println("addCommentToComment: " + commentToCommentDTO);
        return commentBusinessService.addCommentToComment(commentToCommentDTO);
    }

    // ------------
    // 这里可以考虑当一个帖子删除以后 同步标记这个帖子相关的所有评论都为删除状态
    // ------------
    @PreAuthorize("hasAnyAuthority('comment:delete:own')")
    @DeleteMapping("/{commentId}")
    public ResponseEntity<Result> deleteComment(@PathVariable Long commentId){
        System.out.println("deleteComment: " + commentId);
        return commentBusinessService.deleteComment(commentId);
    }

    @PreAuthorize("hasAnyAuthority('comment:update:own')")
    @PutMapping("/update")
    public ResponseEntity<Result> updateComment(
            @Validated({ValidationGroups.Comment.class})
            @RequestBody CommonContentDTO commonContentDTO
            ) {
        System.out.println("updateComment: " + commonContentDTO);
        return commentBusinessService.updateComment(commonContentDTO);
    }

    @GetMapping("/location/{commentId}")
    public ResponseEntity<Result> getComentLocation(
            @PathVariable(name = "commentId") Long commentId
    ) {
        return commentBusinessService.getCommentLocation(commentId);
    }
}
