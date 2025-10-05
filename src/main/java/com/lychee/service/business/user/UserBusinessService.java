package com.lychee.service.business.user;

import com.lychee.dto.auth.ActiveAccountDTO;
import com.lychee.dto.auth.UserVerifyEmailDTO;
import com.lychee.dto.user.UserChangePasswordDTO;
import com.lychee.dto.user.UserChangeUsernameDTO;
import com.lychee.dto.user.UserInfoUpdateDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface UserBusinessService {

    ResponseEntity<Result> logout(String deviceId);

    ResponseEntity<Result> getUserInfo(Long userId);

    ResponseEntity<Result> changePassword(UserChangePasswordDTO userChangePasswordDTO);

    ResponseEntity<Result> updateUserInfo(UserInfoUpdateDTO userInfoUpdateDTO);

    ResponseEntity<Result> sendVerifyEmail(UserVerifyEmailDTO userVerifyEmailDTO);

    ResponseEntity<Result> verifyEmail(ActiveAccountDTO activeAccountDTO);

    ResponseEntity<Result> changeUsername(UserChangeUsernameDTO userChangeUsernameDTO);

    ResponseEntity<Result> getCommentsByUserId(
                                                     Integer currentPage,
                                                     Integer pageSize,
                                                     Boolean isAsc);

    ResponseEntity<Result> getPostsByUserId(
            Long userId,
            Integer currentPage,
            Integer pageSize,
            Boolean isAsc
    );



}
