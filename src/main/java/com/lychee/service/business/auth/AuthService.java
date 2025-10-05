package com.lychee.service.business.auth;

import com.lychee.dto.auth.RefreshTokenDTO;
import com.lychee.dto.auth.UserForgetPasswordDTO;
import com.lychee.dto.auth.UserForgetPasswordResetDTO;
import com.lychee.dto.auth.UserRegisterDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface  AuthService {
    ResponseEntity<Result> login(UserRegisterDTO userRegisterDTO);
    ResponseEntity<Result> refreshAccessToken(RefreshTokenDTO refreshTokenDTO);
    ResponseEntity<Result> sendForgetPasswordCode(UserForgetPasswordDTO userForgetPasswordDTO);
    ResponseEntity<Result> verifyForgetPasswordCode(UserForgetPasswordDTO userForgetPasswordDTO, String code);
    ResponseEntity<Result> resetPassword(UserForgetPasswordResetDTO userForgetPasswordResetDTO);
}
