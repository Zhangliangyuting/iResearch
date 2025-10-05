package com.lychee.controller.permission;

import com.lychee.dto.permission.AddNewRoleDTO;
import com.lychee.dto.permission.UpdateRolePermissionDTO;
import com.lychee.dto.permission.UpdateUserRoleDTO;
import com.lychee.result.Result;
import com.lychee.service.business.permission.PermissionBusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/permission")
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionBusinessService permissionBusinessService;

    //只显示role等级比当前用户最高身份低的role信息
    @PreAuthorize("hasAnyAuthority('permission:role-detail:any')")
    @GetMapping("/role-detail")
    public ResponseEntity<Result> getRoleDetailList(){
        return permissionBusinessService.getRoleDetailList();
    }


    // 给用户分配角色
    @PreAuthorize("hasAnyAuthority('permission:update-user-role:any')")
    @PutMapping("/user-role")
    public ResponseEntity<Result> updateUserRole(
            @Validated @RequestBody UpdateUserRoleDTO updateUserRoleDTO
    ){
        return permissionBusinessService.updateUserRole(updateUserRoleDTO);
    }

    // 更新role和permission的关系
    @PreAuthorize("hasAnyAuthority('permission:update-role-permission:any')")
    @PutMapping("/role-permission")
    public ResponseEntity<Result> updateRolePermission(
            @Validated @RequestBody UpdateRolePermissionDTO updateRolePermissionDTO
    ){
        System.out.println("updateRolePermissionDTO = " + updateRolePermissionDTO);
        return permissionBusinessService.updateRolePermission(updateRolePermissionDTO);
    }

    // 添加新的角色并分配权限
    @PreAuthorize("hasAnyAuthority('permission:add-role-permission:any')")
    @PostMapping("/role-permission")
    public ResponseEntity<Result> addRolePermission(
            @Validated @RequestBody AddNewRoleDTO addNewRoleDTO
    ){
        return permissionBusinessService.addNewRole(addNewRoleDTO);
    }

    @PreAuthorize("hasAnyAuthority('permission:delete-role:any')")
    @DeleteMapping("/role/{id}")
    public ResponseEntity<Result> deleteRole(
            @PathVariable("id") Long id
    ){
        return permissionBusinessService.deleteRole(id);
    }
}
