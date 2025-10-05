package com.lychee.service.business.admin.impl;

import com.lychee.domain.user.User;
import com.lychee.dto.admin.ForceChangePasswordDTO;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.enums.StatusEnum;
import com.lychee.exception.BusinessException;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.service.builder.VOBuilder;
import com.lychee.service.business.admin.AdminUserService;
import com.lychee.service.data.comment.CommentService;
import com.lychee.service.data.post.DiscussPostService;
import com.lychee.service.data.user.UserService;
import com.lychee.service.handler.PermissionHandler;
import com.lychee.service.handler.UserHandler;
import com.lychee.service.validator.UserValidator;
import com.lychee.util.security.PasswordUtil;
import com.lychee.util.security.SecurityUtils;
import com.lychee.vo.admin.DetailUserInfoPageVO;
import com.lychee.vo.admin.DetailedUserInfoVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminUserServiceImpl implements AdminUserService {

    private final UserService userService;
    private final UserValidator userValidator;
    private final DiscussPostService discussPostService;
    private final CommentService commentService;
    private final VOBuilder voBuilder;
    private final PermissionHandler permissionHandler;
    private final UserHandler userHandler;


    @Override
    public ResponseEntity<Result>getUserInfo(Integer currentPage, Integer pageSize, Boolean isAsc) {

        Long currentId = SecurityUtils.mustGetLoginUserId();
        Integer roleLevel = permissionHandler.getUserRoleLevel(currentId);
        DetailUserInfoPageVO detailUserInfoPageVO = new DetailUserInfoPageVO();
        List<DetailedUserInfoVO> detailedUserInfoVOS =
                userService.getUsers(currentId, currentPage, pageSize, roleLevel)
                        .stream()
                        .map((item) -> {
                            DetailedUserInfoVO detailedUserInfoVO = new DetailedUserInfoVO();
                            BeanUtils.copyProperties(item, detailedUserInfoVO);
                            detailedUserInfoVO.setPostCount(discussPostService.getDiscussPostRows(item.getId(), 0L));
                            detailedUserInfoVO.setCommentCount(commentService.getCommentCountByUserId(item.getId()));
                            detailedUserInfoVO.setAccessControl(voBuilder.buildAccessControlVO(item.getId()));
                            return detailedUserInfoVO;
                        })
                        .toList();
        detailUserInfoPageVO.setCurrentPage(currentPage);
        detailUserInfoPageVO.setLimit(pageSize);
        detailUserInfoPageVO.setTotalRows(userService.getUserCountWithLowerLevel(currentId, roleLevel));
        detailUserInfoPageVO.setUserInfoList(detailedUserInfoVOS);
        return ResultResponse.success(detailUserInfoPageVO);
    }

    @Override
    public ResponseEntity<Result> getUserList(Integer currentPage, Integer pageSize, Boolean isAsc, String username) {
        Long currentId = SecurityUtils.mustGetLoginUserId();
        Integer roleLevel = permissionHandler.getUserRoleLevel(currentId);
        DetailUserInfoPageVO detailUserInfoPageVO = new DetailUserInfoPageVO();
        List<DetailedUserInfoVO> detailedUserInfoVOS =
                userService.getUsers(currentId, username, currentPage, pageSize, roleLevel)
                        .stream()
                        .map((item) -> {
                            DetailedUserInfoVO detailedUserInfoVO = new DetailedUserInfoVO();
                            BeanUtils.copyProperties(item, detailedUserInfoVO);
                            detailedUserInfoVO.setPostCount(discussPostService.getDiscussPostRows(item.getId(), 0L));
                            detailedUserInfoVO.setCommentCount(commentService.getCommentCountByUserId(item.getId()));
                            detailedUserInfoVO.setAccessControl(voBuilder.buildAccessControlVO(item.getId()));
                            return detailedUserInfoVO;
                        })
                        .toList();
        System.out.println("users = " + detailedUserInfoVOS.stream().map(DetailedUserInfoVO::getId).toList());
        detailUserInfoPageVO.setCurrentPage(currentPage);
        detailUserInfoPageVO.setLimit(pageSize);
        detailUserInfoPageVO.setTotalRows(userService.getUserCountWithLowerLevel(currentId, roleLevel, username));
        detailUserInfoPageVO.setUserInfoList(detailedUserInfoVOS);

        return ResultResponse.success(detailUserInfoPageVO);
    }

    @Override
    public ResponseEntity<Result> changePassword(Long userId, ForceChangePasswordDTO forceChangePasswordDTO) {

        User userDomain = userValidator.validateUserIdExists(userId);
        String newRawPassword = forceChangePasswordDTO.getNewPassword();
        if (!userService.updatePassword(userId, PasswordUtil.encode(newRawPassword)))
            throw new BusinessException(ResultCodeEnum.USER_PASSWORD_UPDATE_ERROR);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> activateUser(Long userId) {

        User domain = userValidator.validateUserIdExists(userId);
        userService.updateStatus(userId, StatusEnum.NORMAL);
        userHandler.updateUserCache(userId);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> disableUser(Long userId) {

        User domain = userValidator.validateUserIdExists(userId);
        userService.updateStatus(userId, StatusEnum.DISABLED);
        userHandler.updateUserCache(userId);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> deleteUser(Long userId) {

        User domain = userValidator.validateUserIdExists(userId);
        userService.updateStatus(userId, StatusEnum.DELETED);
        userHandler.updateUserCache(userId);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> logout(Long userId) {

        // TODO: 这里需要删除用户的session
        // 逻辑改变
        return ResultResponse.success(null);
    }
}
