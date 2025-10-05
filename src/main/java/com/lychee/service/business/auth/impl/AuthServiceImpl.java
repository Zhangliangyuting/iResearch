package com.lychee.service.business.auth.impl;

import com.lychee.constants.KafkaEventType;
import com.lychee.constants.RedisKeyConstants;
import com.lychee.domain.user.User;
import com.lychee.dto.auth.RefreshTokenDTO;
import com.lychee.dto.auth.UserForgetPasswordDTO;
import com.lychee.dto.auth.UserForgetPasswordResetDTO;
import com.lychee.dto.auth.UserRegisterDTO;
import com.lychee.exception.BusinessException;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.service.business.auth.AuthService;
import com.lychee.service.business.captcha.CaptchaService;
import com.lychee.service.data.user.UserService;
import com.lychee.service.builder.EmailBuilder;
import com.lychee.service.handler.EventHandler;
import com.lychee.util.security.PasswordUtil;
import com.lychee.service.handler.TokenHandler;
import com.lychee.service.validator.CaptchaValidator;
import com.lychee.service.validator.UserValidator;
import com.lychee.vo.auth.NewAccessTokenVO;
import com.lychee.vo.auth.TokenInfoVO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final TokenHandler tokenHandler;
    private final CaptchaValidator captchaValidator;
    private final UserValidator userValidator;
    private final EmailBuilder emailBuilder;
    private final CaptchaService captchaService;
    private final EventHandler eventHandler;


    @Override
    public ResponseEntity<Result> login(UserRegisterDTO userRegisterDTO) {

        // symbol 这里让前端运行的时候生成固定的uuid 然后存到localstorage中 用来做设备标识符
//        System.out.println("login =================== " + userRegisterDTO);
        captchaValidator.validateAndClearGraphCaptchaVerifiedFlag(RedisKeyConstants.LOGIN, userRegisterDTO.getSymbol());
        User loginUser = userValidator.validateLoginCredentials(userRegisterDTO);
        // userValidator.validateIfIsBlocked(loginUser); // 目前status标志位已经不能用来验证是否验证过邮箱 这里的值要重新考虑
//        tokenHandler.invalidateExistingToken(loginUser.getId());
        TokenInfoVO tokenInfoVO = tokenHandler.generateAndStoreToken(loginUser, userRegisterDTO.getSymbol());
        return ResultResponse.success(tokenInfoVO);
    }

    @Override
    public ResponseEntity<Result> refreshAccessToken(RefreshTokenDTO refreshTokenDTO) {

        NewAccessTokenVO newAccessTokenVO = tokenHandler.refreshAccessToken(refreshTokenDTO);
        return ResultResponse.success(newAccessTokenVO);
    }

    @Override
    public ResponseEntity<Result> sendForgetPasswordCode(UserForgetPasswordDTO userForgetPasswordDTO) {

        captchaValidator.validateAndClearGraphCaptchaVerifiedFlag(
                RedisKeyConstants.FORGET_PASSWORD,
                userForgetPasswordDTO.getSymbol());

        // 构造邮件内容
        User user = userService.getUserByEmail(userForgetPasswordDTO.getEmail());
        if (user == null)
            throw new BusinessException(ResultCodeEnum.USER_NOT_FOUND);
        String code = captchaService.generateSixDigitCaptcha(
                RedisKeyConstants.FORGET_PASSWORD,
                userForgetPasswordDTO.getEmail());
        String html = emailBuilder.buildSixCodeVerifyHtml(code);

        // 将邮件发送的事件放入Kafka队列
        eventHandler.sendHtmlEmail(user.getEmail(), "GForo: Reset Password", html,
                KafkaEventType.FORGET_PASSWORD);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> verifyForgetPasswordCode(UserForgetPasswordDTO userForgetPasswordDTO, String code) {

//        System.out.println("verifyForgetPasswordCode =================== " + userForgetPasswordDTO);
//        System.out.println("verified reset password code =================== " + code);
        captchaValidator.validateSixDigitCaptcha(
                RedisKeyConstants.FORGET_PASSWORD,
                userForgetPasswordDTO.getEmail(),
                code);
        captchaValidator.markSixDigitCaptchaAsVerified(
                RedisKeyConstants.FORGET_PASSWORD,
                userForgetPasswordDTO.getEmail());
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> resetPassword(UserForgetPasswordResetDTO userForgetPasswordResetDTO) {

        captchaValidator.validateAndClearSixDigitCaptchaVerifiedFlag(
                RedisKeyConstants.FORGET_PASSWORD ,
                userForgetPasswordResetDTO.getEmail());
        User existUser = userValidator.validateEmailExists(userForgetPasswordResetDTO.getEmail());
        String newPassword = PasswordUtil.encode(userForgetPasswordResetDTO.getPassword());
        boolean res = userService.updatePassword(existUser.getId(), newPassword);
        if (!res) {
            return ResultResponse.error(ResultCodeEnum.SQL_UPDATING_ERROR);
        }

        return ResultResponse.success(null);
    }
}
