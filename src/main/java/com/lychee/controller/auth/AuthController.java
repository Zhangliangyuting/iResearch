package com.lychee.controller.auth;

import com.lychee.dto.auth.RefreshTokenDTO;
import com.lychee.dto.auth.UserRegisterDTO;
import com.lychee.dto.auth.UserForgetPasswordDTO;
import com.lychee.dto.auth.UserForgetPasswordResetDTO;
import com.lychee.result.Result;
import com.lychee.service.business.auth.AuthService;
import com.lychee.validation.ValidationGroups;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * 验证是否通过验证 并登录
     * @param userRegisterDTO
     * @return
     */
    @PostMapping("/login")
    public ResponseEntity<Result> login(
            @Validated({ValidationGroups.Login.class}) @RequestBody UserRegisterDTO userRegisterDTO) {
        return authService.login(userRegisterDTO);
    }

    /**
     * 刷新token
     * @param refreshTokenDTO
     * @return
     */
    @PostMapping("/refresh-token")
    public ResponseEntity<Result> refresh(
           @Validated @RequestBody RefreshTokenDTO refreshTokenDTO) {
        System.out.println("refreshToken ===" + refreshTokenDTO);
        return authService.refreshAccessToken(refreshTokenDTO);
    }

    /**
     * 忘记密码
     * @param userForgetPasswordDTO
     * @return 返回六位数验证码
     */
    @PostMapping("/forget-password/send-code")
    public ResponseEntity<Result> getSixDigVerifyCode(
            @Validated @RequestBody UserForgetPasswordDTO userForgetPasswordDTO) {
        return authService.sendForgetPasswordCode(userForgetPasswordDTO);
    }

    @PostMapping("/forget-password/{verify-code}")
    public ResponseEntity<Result> verifySixDigCode(
            @Validated @RequestBody UserForgetPasswordDTO userForgetPasswordDTO,
            @PathVariable("verify-code") String code) {
        return authService.verifyForgetPasswordCode(userForgetPasswordDTO, code);
    }

    @PostMapping("/forget-password/reset")
    public ResponseEntity<Result> resetPassword(
            @Validated @RequestBody UserForgetPasswordResetDTO userForgetPasswordResetDTO
            ) {
        return authService.resetPassword(userForgetPasswordResetDTO);
    }

}
