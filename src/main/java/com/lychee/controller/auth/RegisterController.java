package com.lychee.controller.auth;

import com.lychee.dto.auth.ActiveAccountDTO;
import com.lychee.dto.auth.UserRegisterDTO;
import com.lychee.result.Result;
import com.lychee.service.business.auth.RegisterService;
import com.lychee.validation.ValidationGroups;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/register")
@RequiredArgsConstructor
public class RegisterController {

    private final RegisterService registerService;

    /**
     * 注册用户
     * @param userRegisterDTO
     * @return Result
     */
    @PostMapping
    public ResponseEntity<Result> registerAccount(
            @Validated({ValidationGroups.Register.class}) @RequestBody UserRegisterDTO userRegisterDTO) {
        return registerService.registerAccount(userRegisterDTO);
    }

    @PostMapping("/activate")
    public ResponseEntity<Result> activateAccount(
            @Validated @RequestBody ActiveAccountDTO activeAccountDTO
    ) {
        return registerService.activateAccount(activeAccountDTO);
    }


}
