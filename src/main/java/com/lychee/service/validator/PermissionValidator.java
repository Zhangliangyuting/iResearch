package com.lychee.service.validator;

import com.lychee.domain.permission.Permission;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.exception.BusinessException;
import com.lychee.service.data.permission.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PermissionValidator {

    private final PermissionService permissionService;

    public void checkPermissionIds(List<Long> permissionIds) {

        if (permissionIds == null || permissionIds.isEmpty())
            return ;

        List<Permission> allPermissions = permissionService.getAllPermissions();
        long validCount = allPermissions.stream()
                .mapToLong(Permission::getId)
                .filter(permissionIds::contains)
                .count();
        if (validCount != permissionIds.size())
            throw new BusinessException(ResultCodeEnum.PERMISSION_NOT_EXISTS);
    }
}
