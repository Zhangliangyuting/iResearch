package com.lychee.service.data.permission;

import com.lychee.domain.permission.Permission;

import java.util.List;

public interface PermissionService {

    Boolean addPermission(Permission permission);

    Boolean deletePermissionById(Long id);

    String getCodeById(Long id);

    List<String> getCodesByIds(List<Long> ids);

    List<Permission> getPermissionsByIds(List<Long> ids);

    List<Permission> getAllPermissions();
}
