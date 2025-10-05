package com.lychee.service.business.admin;

import com.lychee.dto.admin.ForceChangePasswordDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface AdminUserService {

    ResponseEntity<Result> getUserInfo(Integer currentPage, Integer pageSize, Boolean isAsc);

    ResponseEntity<Result> getUserList(Integer currentPage, Integer pageSize, Boolean isAsc, String username);

    ResponseEntity<Result> changePassword(Long userId, ForceChangePasswordDTO forceChangePasswordDTO);

    ResponseEntity<Result> activateUser(Long userId);

    ResponseEntity<Result> disableUser(Long userId);

    ResponseEntity<Result> deleteUser(Long userId);

    ResponseEntity<Result> logout(Long userId);
}
