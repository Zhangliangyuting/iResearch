package com.lychee.controller.captcha;

import com.lychee.dto.captcha.GraphCaptchaDTO;
import com.lychee.result.Result;
import com.lychee.service.business.captcha.CaptchaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/captcha")
@RequiredArgsConstructor
public class CaptchaController {

    private final CaptchaService captchaService;

    /**
     * 获取验证码
     * @return
     */
    @GetMapping()
    public ResponseEntity<Result> getCaptchaInfo(){
       return captchaService.generateGraphCaptcha();
    }

    @PostMapping
    public ResponseEntity<Result> checkCaptcha(
            @Validated @RequestBody GraphCaptchaDTO graphCaptchaDTO
            ) {
        return captchaService.verifyGraphCaptcha(graphCaptchaDTO);
    }

    /**
     * 切换验证码需要对之前存储的验证码进行删除
     * 节省存储空间
     * @return
     */
    @DeleteMapping("/{captchaId}")
    public ResponseEntity<Result> logout(@PathVariable String captchaId) {
        return captchaService.deleteGraphCaptcha(captchaId);
    }
}
