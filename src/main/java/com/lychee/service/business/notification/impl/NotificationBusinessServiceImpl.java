package com.lychee.service.business.notification.impl;

import com.lychee.converter.NotificationConverter;
import com.lychee.domain.notification.Notification;
import com.lychee.domain.notification.NotificationRead;
import com.lychee.dto.notification.AdminAddNotificationDTO;
import com.lychee.dto.notification.AdminUpdateNotificationDTO;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.service.builder.VOBuilder;
import com.lychee.service.business.notification.NotificationBusinessService;
import com.lychee.service.data.notification.NotificationReadService;
import com.lychee.service.data.notification.NotificationService;
import com.lychee.service.handler.EventHandler;
import com.lychee.util.security.SecurityUtils;
import com.lychee.vo.notification.AdminNotificationPageVO;
import com.lychee.vo.notification.AdminNotificationVO;
import com.lychee.vo.notification.UserNotificationPageVO;
import com.lychee.vo.notification.UserNotificationVO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class NotificationBusinessServiceImpl implements NotificationBusinessService {

    private final NotificationReadService notificationReadService;
    private final NotificationService notificationService;
    private final EventHandler eventHandler;
    private final VOBuilder voBuilder;

    @Override
    public ResponseEntity<Result> isUnreadNotification() {
        Long userId = SecurityUtils.mustGetLoginUserId();
        if (notificationService.getUnreadNotificationCount(userId) > 0) {
            return ResultResponse.success(null);
        }
        return ResultResponse.error(ResultCodeEnum.NO_UNREAD_NOTIFICATIONS);
    }

    @Override
    public ResponseEntity<Result> getNotification(Integer currentPage, Integer pageSize, Boolean isAsc) {

        Long totalRows = notificationService.getNotificationCount(0L);
//        Page<Notification> page = new Page<>(currentPage, pageSize);
        List<AdminNotificationVO> res = notificationService.getAllNotifications(0L, currentPage, pageSize, isAsc)
                .stream()
                .map(NotificationConverter::toAdminNotificationVO)
                .toList();
        return ResultResponse.success(
                AdminNotificationPageVO.builder()
                        .currentPage(currentPage)
                        .pageSize(pageSize)
                        .totalRows(totalRows)
                        .notificationList(res)
                        .build()
        );
    }

    @Override
    public ResponseEntity<Result> publishNotification(AdminAddNotificationDTO dto) {

        Long userId = SecurityUtils.mustGetLoginUserId();
        Notification notification = NotificationConverter.toNotification(dto, userId, 0L);
        notificationService.addNotification(notification);
        eventHandler.notifySystem(notification);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> modifyNotification(AdminUpdateNotificationDTO dto) {

        Notification notification = NotificationConverter.toNotification(dto);
        notificationService.updateNotification(notification);
        notificationReadService.deleteByNotificationId(notification.getId());
        eventHandler.notifySystem(notification);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> deleteNotification(Long id) {

        notificationService.deleteNotification(id);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> getAllMyNotification(Integer currentPage, Integer pageSize, Boolean isAsc) {

        Long userId = SecurityUtils.mustGetLoginUserId();
        List<UserNotificationVO> res = notificationService.getAllNotifications(userId, currentPage, pageSize, isAsc)
                .stream()
                .map(NotificationConverter::toUserNotificationVO)
                .toList();
        res = voBuilder.assembleUserNotificationListVO(res, userId);
        return ResultResponse.success(
                UserNotificationPageVO.builder()
                        .currentPage(currentPage)
                        .pageSize(pageSize)
                        .totalRows(notificationService.getNotificationCount(userId))
                        .notificationList(res)
                        .build()
        );
    }

    @Override
    public ResponseEntity<Result> getMyUnreadNotification(Integer currentPage, Integer pageSize) {
        Long userId = SecurityUtils.mustGetLoginUserId();
        List<UserNotificationVO> res = notificationService.getUnreadNotifications(userId, currentPage, pageSize)
                .stream()
                .map(NotificationConverter::toUserNotificationVO)
                .toList();
        res = voBuilder.assembleUserNotificationListVO(res, userId);
        return ResultResponse.success(
                UserNotificationPageVO.builder()
                        .currentPage(currentPage)
                        .pageSize(pageSize)
                        .totalRows(notificationService.getUnreadNotificationCount(userId))
                        .notificationList(res)
                        .build()
        );
    }

    @Override
    public ResponseEntity<Result> getMyReadNotification(Integer currentPage, Integer pageSize) {
        Long userId = SecurityUtils.mustGetLoginUserId();
        List<UserNotificationVO> res = notificationService.getReadNotifications(userId, currentPage, pageSize)
                .stream()
                .map(NotificationConverter::toUserNotificationVO)
                .toList();
        res = voBuilder.assembleUserNotificationListVO(res, userId);
        return ResultResponse.success(
                UserNotificationPageVO.builder()
                        .currentPage(currentPage)
                        .pageSize(pageSize)
                        .totalRows(notificationService.getReadNotificationCount(userId))
                        .notificationList(res)
                        .build()
        );
    }

    @Override
    public ResponseEntity<Result> readNotification(Long id) {

        Long userId = SecurityUtils.mustGetLoginUserId();
        Notification notification = notificationService.getNotificationById(id);
        System.out.println("notification = " + notification);
        System.out.println("notification.getTargetId() = " + notification.getTargetId());
        System.out.println("userId = " + userId);
        if (notification.getTargetId() != 0L && !notification.getTargetId().equals(userId))
            return ResultResponse.error(ResultCodeEnum.NOTIFICATION_NOT_FOUND);
        NotificationRead notificationRead = notificationReadService.getByUserIdAndNotificationId(userId, id);
        if (notificationRead == null)
            notificationReadService.add(
                    NotificationRead.builder()
                            .notificationId(id)
                            .userId(userId)
                            .readTime(new Date())
                            .build()
            );
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> readAllNotification() {

        Long userId = SecurityUtils.mustGetLoginUserId();
        List<Long> readIds = notificationReadService.getByUserId(userId)
                .stream()
                .map(NotificationRead::getNotificationId)
                .toList();
        List<Long> allIds = notificationService.getAllNotifications(userId)
                .stream()
                .map(Notification::getId)
                .toList();
        List<Long> unreadIds = allIds.stream()
                .filter(id -> !readIds.contains(id))
                .toList();

        if (!unreadIds.isEmpty()) {
            List<NotificationRead> notificationReads = unreadIds.stream()
                    .map(id -> NotificationRead.builder()
                            .notificationId(id)
                            .userId(userId)
                            .readTime(new Date())
                            .build())
                    .toList();
            notificationReadService.add(notificationReads);
        }
        return ResultResponse.success(null);
    }
}
