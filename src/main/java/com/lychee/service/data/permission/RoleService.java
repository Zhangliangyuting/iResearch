package com.lychee.service.data.permission;

import com.lychee.domain.permission.Role;
import com.lychee.enums.StatusEnum;

import java.util.List;

public interface RoleService {

    void addRole(Role role);
    Role getRoleById(Long id);
    void updateRole(Role role);
    String getRoleNameById(Long id);
    List<String> getRoleNamesByIds(List<Long> ids);
    Integer getLowestRoleLevelByIds(List<Long> ids);
    List<Role> getAllRoles();
    Boolean deleteRoleById(Long id);
    Boolean changeRoleStatusById(Long id, StatusEnum status);
}
