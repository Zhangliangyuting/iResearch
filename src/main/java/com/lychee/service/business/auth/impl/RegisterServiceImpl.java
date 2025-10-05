package com.lychee.service.business.auth.impl;

import com.lychee.constants.KafkaEventType;
import com.lychee.constants.RedisKeyConstants;
import com.lychee.converter.UserConverter;
import com.lychee.domain.user.User;
import com.lychee.domain.permission.UserRole;
import com.lychee.dto.auth.ActiveAccountDTO;
import com.lychee.dto.auth.UserRegisterDTO;
import com.lychee.enums.RoleEnum;
import com.lychee.exception.BusinessException;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.service.base.RedisService;
import com.lychee.service.builder.EmailBuilder;
import com.lychee.service.business.auth.RegisterService;
import com.lychee.service.business.captcha.CaptchaService;
import com.lychee.service.business.title.TitleBusinessService;
import com.lychee.service.data.permission.UserRoleService;
import com.lychee.service.data.title.TitleService;
import com.lychee.service.data.title.UserTitleService;
import com.lychee.service.data.user.UserService;
import com.lychee.service.handler.EventHandler;
import com.lychee.service.limiter.EmailRateLimiter;
import com.lychee.service.validator.CaptchaValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService {

    private final TitleBusinessService titleBusinessService;
    private final TitleService titleService;
    private final UserTitleService userTitleService;
    @Value("${email.active-account.request-expire-time-minutes}")
    private Long emailRequestExpireTimeMinutes;
    private final UserService userService;
    private final RedisService redisService;
    private final EmailBuilder emailBuilder;
    private final EmailRateLimiter emailRateLimiter;
    private final CaptchaValidator captchaValidator;
    private final CaptchaService captchaService;
    private final UserRoleService userRoleService;
    private final EventHandler eventHandler;


    @Override
    public ResponseEntity<Result> registerAccount(UserRegisterDTO userRegisterDTO) {

        // 校验图形验证码
        captchaValidator.validateAndClearGraphCaptchaVerifiedFlag(RedisKeyConstants.REGISTER, userRegisterDTO.getSymbol());

        // 检查redis是否存在正在注册的用户使用该邮箱
        if (redisService.hasKey(RedisKeyConstants.buildRegisterEmailIntervalKey(userRegisterDTO.getEmail())))
            throw new BusinessException(ResultCodeEnum.ACCOUNT_IS_REGISTERING);
        if (userService.existsByEmail(userRegisterDTO.getEmail()))
            throw new BusinessException(ResultCodeEnum.EMAIL_ALERADY_REGISTERED);
        if (userService.existsByUsername(userRegisterDTO.getUsername()))
            throw new BusinessException(ResultCodeEnum.USERNAME_ALREADY_REGISTERED);

        User userDomain = UserConverter.toDomain(userRegisterDTO);


        emailRateLimiter.check(userDomain.getEmail());
        // 先保存到redis
        redisService.setObjectTemporarilyByMinutes(
                RedisKeyConstants.buildRegisterEmailIntervalKey(userDomain.getEmail()),
                userDomain,
                emailRequestExpireTimeMinutes
        );

        // 构建邮件内容
        String code = captchaService.generateSixDigitCaptcha(
                RedisKeyConstants.ACTIVATE_ACCOUNT ,
                userDomain.getEmail());
        String link = emailBuilder.buildActivationLink(userDomain.getEmail(), code);
        String html = emailBuilder.buildSixCodeVerifyHtml(code, link);

        // 将事件发送到Kafka 异步消费
        eventHandler.sendHtmlEmail(
                userDomain.getEmail(),
                "iResearch: Active Account",
                html,
                KafkaEventType.REGISTER_ACCOUNT);

        return ResultResponse.success(null);
    }


    @Transactional
    @Override
    public ResponseEntity<Result> activateAccount(ActiveAccountDTO activeAccountDTO) {

        if (!redisService.hasKey(RedisKeyConstants.buildRegisterEmailIntervalKey(activeAccountDTO.getEmail())))
            throw new BusinessException(ResultCodeEnum.VERIFY_EXPIRED);
        captchaValidator.validateSixDigitCaptcha(
                RedisKeyConstants.ACTIVATE_ACCOUNT,
                activeAccountDTO.getEmail(),
                activeAccountDTO.getSixDigitCaptcha());
        User user = redisService.getObject(
                RedisKeyConstants.buildRegisterEmailIntervalKey(activeAccountDTO.getEmail()),
                User.class
        );
        redisService.delete(RedisKeyConstants.buildRegisterEmailIntervalKey(activeAccountDTO.getEmail()));
        // 在用户表添加用户
        userService.addUser(user);
        // 给用户分配角色
        userRoleService.addUserRole(new UserRole(user.getId(), RoleEnum.ROLE_USER.getCode()));
        // 刷新用户title
        titleBusinessService.refreshUserExpTitle(user.getId());
        return ResultResponse.success(null);
    }
}
