package com.lychee.service.business.permission.impl;

import com.lychee.converter.PermissionConverter;
import com.lychee.converter.RoleConverter;
import com.lychee.domain.permission.BoardPoster;
import com.lychee.domain.permission.Role;
import com.lychee.domain.permission.UserRole;
import com.lychee.dto.permission.AddNewRoleDTO;
import com.lychee.dto.permission.UpdateRolePermissionDTO;
import com.lychee.dto.permission.UpdateUserRoleDTO;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.exception.BusinessException;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.service.builder.VOBuilder;
import com.lychee.service.business.permission.PermissionBusinessService;
import com.lychee.service.data.permission.*;
import com.lychee.service.handler.EventHandler;
import com.lychee.service.handler.PermissionHandler;
import com.lychee.service.validator.BoardValidator;
import com.lychee.service.validator.PermissionValidator;
import com.lychee.service.validator.RoleValidator;
import com.lychee.service.validator.UserValidator;
import com.lychee.util.security.SecurityUtils;
import com.lychee.vo.auth.RoleDetailItemVO;
import com.lychee.vo.auth.RoleDetailsVO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionBusinessServiceImpl implements PermissionBusinessService {

    private final RoleService roleService;
    private final VOBuilder voBuilder;
    private final UserValidator userValidator;
    private final RoleValidator roleValidator;
    private final BoardValidator boardValidator;
    private final UserRoleService userRoleService;
    private final BoardPosterService boardPosterService;
    private final PermissionHandler permissionHandler;
    private final PermissionService permissionService;
    private final PermissionValidator permissionValidator;
    private final RolePermissionService rolePermissionService;
    private final EventHandler eventHandler;

    @Override
    public ResponseEntity<Result> getRoleDetailList(){

        Integer roleLevel = SecurityUtils.getUserLevel();
        RoleDetailsVO roleDetailsVO = new RoleDetailsVO();
        List<Role> roles = roleService.getAllRoles()
                .stream()
                .filter(role -> role.getLevel() > roleLevel)
                .toList();
        List<RoleDetailItemVO> roleDetailItemVOS = roles.stream()
                .map(voBuilder::buildRoleDetailItemVO)
                .toList();
        roleDetailsVO.setRoleDetailsList(roleDetailItemVOS);
        roleDetailsVO.setPermissionsList(
                permissionService.getAllPermissions()
                        .stream()
                        .map(PermissionConverter::toSimplePermissionVO)
                        .filter(pms -> pms.getLevel() > roleLevel)
                        .toList()
        );
        return ResultResponse.success(roleDetailsVO);
    }

    @Transactional
    @Override
    public ResponseEntity<Result> updateUserRole(UpdateUserRoleDTO updateUserRoleDTO) {

        System.out.println("updateRoleDTO: " + updateUserRoleDTO);
        // 1. 校验被更新的用户是否存在
        userValidator.validateUserIdExists(updateUserRoleDTO.getUserId());
        roleValidator.checkLevel(permissionHandler.getUserRoleLevel(updateUserRoleDTO.getUserId()));
        // 2. 校验被更新的角色是否存在
        roleValidator.checkRoleIds(updateUserRoleDTO.getRoleIds());
        // 3. 如果boardId存在 则校验boardId是否存在
        if (updateUserRoleDTO.getBoardIds() != null && !updateUserRoleDTO.getBoardIds().isEmpty())
            boardValidator.checkBoardIds(updateUserRoleDTO.getBoardIds());
        // 4. 更新用户角色 user_role board_poster
        userRoleService.deleteUserRolesByUserId(updateUserRoleDTO.getUserId());
        userRoleService.addUserRoles(updateUserRoleDTO.getRoleIds()
                .stream()
                .map(item -> new UserRole(updateUserRoleDTO.getUserId(), item))
                .toList()
        );
        if (updateUserRoleDTO.getBoardIds() != null) {
            boardPosterService.deleteBoardPosterByUserId(updateUserRoleDTO.getUserId());
            boardPosterService.addBoardPosters(updateUserRoleDTO.getBoardIds()
                    .stream()
                    .map(item -> new BoardPoster(updateUserRoleDTO.getUserId(), item))
                    .toList()
            );
        }
        eventHandler.notifyRefreshUserInfo(updateUserRoleDTO.getUserId());
        return ResultResponse.success(null);
    }

    @Transactional
    @Override
    public ResponseEntity<Result> updateRolePermission(UpdateRolePermissionDTO updateRolePermissionDTO) {

        if (SecurityUtils.getUserLevel() > updateRolePermissionDTO.getRoleLevel())
            throw new BusinessException(ResultCodeEnum.ROLE_LEVEL_NOT_ENOUGH);
        roleValidator.checkRoleId(updateRolePermissionDTO.getRoleId());
        roleValidator.checkLevel(updateRolePermissionDTO.getRoleLevel());
        System.out.println("level checked success");
        permissionValidator.checkPermissionIds(updateRolePermissionDTO.getPermissionIds());
        roleService.updateRole(RoleConverter.toRole(updateRolePermissionDTO));
        permissionHandler.updateRolePermission(
                updateRolePermissionDTO.getRoleId(),
                updateRolePermissionDTO.getPermissionIds());
        return ResultResponse.success(null);
    }

    @Transactional
    @Override
    public ResponseEntity<Result> addNewRole(AddNewRoleDTO addNewRoleDTO) {

        roleValidator.checkLevel(addNewRoleDTO.getRoleLevel());
        roleValidator.checkRoleName(addNewRoleDTO.getRoleName());
        permissionValidator.checkPermissionIds(addNewRoleDTO.getPermissionIds());
        Role role = RoleConverter.toRole(addNewRoleDTO);
        roleService.addRole(role);
        permissionHandler.updateRolePermission(role.getId(), addNewRoleDTO.getPermissionIds());
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> deleteRole(Long id) {

        Role role = roleValidator.checkRoleId(id);
        roleValidator.checkLevel(role.getLevel());
        rolePermissionService.deleteRolePermissionsByRoleId(role.getId());
        userRoleService.deleteUserRolesByRoleId(role.getId());
        roleService.deleteRoleById(role.getId());
        return ResultResponse.success(null);
    }

}
