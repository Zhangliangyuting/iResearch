package com.lychee.service.business.captcha;

import com.lychee.dto.captcha.GraphCaptchaDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface CaptchaService {

    ResponseEntity<Result> generateGraphCaptcha();

    ResponseEntity<Result> verifyGraphCaptcha(GraphCaptchaDTO graphCaptchaDTO);

    ResponseEntity<Result> deleteGraphCaptcha(String captchaId);

    String generateSixDigitCaptcha(String scene, String symbol);
}
