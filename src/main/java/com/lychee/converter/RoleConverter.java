package com.lychee.converter;

import com.lychee.domain.permission.Role;
import com.lychee.dto.permission.AddNewRoleDTO;
import com.lychee.dto.permission.UpdateRolePermissionDTO;
import com.lychee.enums.StatusEnum;
import lombok.Data;

import java.util.Date;

@Data
public class RoleConverter {

    public static Role toRole(AddNewRoleDTO dto) {
        Role role = new Role();
        role.setName(dto.getRoleName());
        role.setDescription(dto.getRoleDescription());
        role.setStatus(StatusEnum.NORMAL);
        role.setCreateTime(new Date());
        role.setLevel(dto.getRoleLevel());
        return role;
    }

    public static Role toRole(UpdateRolePermissionDTO dto){
        Role role = new Role();
        role.setId(dto.getRoleId());
        role.setName(dto.getRoleName());
        role.setDescription(dto.getRoleDescription());
        role.setLevel(dto.getRoleLevel());
        return role;
    }
}
