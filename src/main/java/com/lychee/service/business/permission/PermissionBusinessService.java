package com.lychee.service.business.permission;
import com.lychee.dto.permission.AddNewRoleDTO;
import com.lychee.dto.permission.UpdateRolePermissionDTO;
import com.lychee.dto.permission.UpdateUserRoleDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface PermissionBusinessService {

    ResponseEntity<Result> getRoleDetailList();

    ResponseEntity<Result> updateUserRole(UpdateUserRoleDTO updateUserRoleDTO);

    ResponseEntity<Result> updateRolePermission(UpdateRolePermissionDTO updateRolePermissionDTO);

    ResponseEntity<Result> addNewRole(AddNewRoleDTO addNewRoleDTO);

    ResponseEntity<Result> deleteRole(Long id);
}
