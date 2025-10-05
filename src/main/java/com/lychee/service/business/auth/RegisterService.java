package com.lychee.service.business.auth;

import com.lychee.dto.auth.ActiveAccountDTO;
import com.lychee.dto.auth.UserRegisterDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface RegisterService {

    ResponseEntity<Result> registerAccount(UserRegisterDTO userRegisterDTO);

    ResponseEntity<Result> activateAccount(ActiveAccountDTO activeAccountDTO);
}
