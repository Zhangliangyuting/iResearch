package com.lychee.controller.user;

import com.lychee.dto.auth.ActiveAccountDTO;
import com.lychee.dto.user.UserChangePasswordDTO;
import com.lychee.dto.user.UserChangeUsernameDTO;
import com.lychee.dto.user.UserInfoUpdateDTO;
import com.lychee.dto.auth.UserVerifyEmailDTO;
import com.lychee.result.Result;
import com.lychee.service.business.user.UserBusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserBusinessService userBusinessService;

    @PreAuthorize("hasAnyAuthority('user:info:own')")
    @GetMapping("/info")
    public ResponseEntity<Result> getUserInfo(
            @RequestParam(name="userId", required = false) Long userId
    ) {
//        System.out.println("get user info: " + userId);
        return userBusinessService.getUserInfo(userId);
    }

    @PreAuthorize("hasAnyAuthority('user:password:change:own')")
    @PutMapping ("/change-password")
    public ResponseEntity<Result> changePasswoed(
            @Validated @RequestBody UserChangePasswordDTO userChangePasswordDTO) {

        return userBusinessService.changePassword(userChangePasswordDTO);
    }

    @PreAuthorize("hasAnyAuthority('user:username-change:own')")
    @PutMapping("/change-username")
    public ResponseEntity<Result> changeUsername(
            @Validated @RequestBody UserChangeUsernameDTO userChangeUsernameDTO) {

        return userBusinessService.changeUsername(userChangeUsernameDTO);
    }

    @PreAuthorize("hasAnyAuthority('user:update-info:own')")
    @PutMapping("/info")
    public ResponseEntity<Result> updateUserInfo(
            @Validated @RequestBody UserInfoUpdateDTO userInfoUpdateDTO) {
        return userBusinessService.updateUserInfo(userInfoUpdateDTO);
    }

    @PostMapping("/send-verify-email")
    public ResponseEntity<Result> sendChangeEmailVerify(
            @Validated @RequestBody UserVerifyEmailDTO userVerifyEmailDTO) {

        return userBusinessService.sendVerifyEmail(userVerifyEmailDTO);
    }

    @PostMapping("/verify-email")
    public ResponseEntity<Result> verifyChangeEmailCode(
            @Validated @RequestBody ActiveAccountDTO activeAccountDTO
            ) {
//        System.out.println("change email verify " + activeAccountDTO);
        return userBusinessService.verifyEmail(activeAccountDTO);
    }

    @DeleteMapping("/logout")
    public ResponseEntity<Result> logout(
            @RequestHeader(name="gforo-deviceId", required = false) String deviceId
    ) {
        return userBusinessService.logout(deviceId);
    }

    @PreAuthorize("hasAnyAuthority('user:comments')")
    @GetMapping("/comments")
    public ResponseEntity<Result> getComments(
            @RequestParam(name="currentPage", defaultValue = "1") Integer currentPage,
            @RequestParam(name="pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(name="isAsc", defaultValue = "false") Boolean isAsc
    ) {
//        System.out.println("get comments: " + currentPage + " " + pageSize + " " + isAsc);
        return userBusinessService.getCommentsByUserId(currentPage, pageSize, isAsc);
    }

    @PreAuthorize("hasAnyAuthority('user:posts')")
    @GetMapping("/posts")
    public ResponseEntity<Result> getPosts(
            @RequestParam(name="userId", required = false) Long userId,
            @RequestParam(name="currentPage", defaultValue = "1") Integer currentPage,
            @RequestParam(name="pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(name="isAsc", defaultValue = "false") Boolean isAsc
    ) {
//        System.out.println("get posts: " + currentPage + " " + pageSize + " " + isAsc);
        return userBusinessService.getPostsByUserId(userId, currentPage, pageSize, isAsc);
    }

}
