package com.lychee.converter;

import com.lychee.domain.notification.Notification;
import com.lychee.dto.notification.AdminAddNotificationDTO;
import com.lychee.dto.notification.AdminUpdateNotificationDTO;
import com.lychee.enums.EntityTypeEnum;
import com.lychee.enums.NotificationTypeEnum;
import com.lychee.enums.StatusEnum;
import com.lychee.vo.notification.AdminNotificationVO;
import com.lychee.vo.notification.UserNotificationVO;

public class NotificationConverter {

    public static AdminNotificationVO toAdminNotificationVO(Notification notification){
        AdminNotificationVO adminNotificationVO = new AdminNotificationVO();
        adminNotificationVO.setId(notification.getId());
        adminNotificationVO.setTitle(notification.getTitle());
        adminNotificationVO.setContent(notification.getContent());
        adminNotificationVO.setCreateTime(notification.getCreateTime());
        return adminNotificationVO;
    }

    public static UserNotificationVO toUserNotificationVO(Notification notification){
        UserNotificationVO userNotificationVO = new UserNotificationVO();
        userNotificationVO.setId(notification.getId());
        userNotificationVO.setTitle(notification.getTitle());
        userNotificationVO.setContent(notification.getContent());
        userNotificationVO.setCreateTime(notification.getCreateTime());
        userNotificationVO.setType(notification.getType().getValue());
        userNotificationVO.setSenderId(notification.getSenderId());
        userNotificationVO.setEntityId(notification.getEntityId());
        userNotificationVO.setEntityType(notification.getEntityType());
        return userNotificationVO;
    }

    public static Notification toNotification(
            AdminAddNotificationDTO adminAddNotificationDTO,
            Long senderId,
            Long targetId
            ){
        Notification notification = new Notification();
        notification.setTitle(adminAddNotificationDTO.getTitle());
        notification.setContent(adminAddNotificationDTO.getContent());
        notification.setType(NotificationTypeEnum.SYSTEM);
        notification.setStatus(StatusEnum.NORMAL);
        notification.setSenderId(senderId);
        notification.setTargetId(targetId);
        notification.setEntityId(0L);
        notification.setEntityType(EntityTypeEnum.NULL);
        return notification;
    }

    public static Notification toNotification(
            AdminUpdateNotificationDTO dto
    ) {
        Notification notification = new Notification();
        notification.setId(dto.getId());
        notification.setTitle(dto.getTitle());
        notification.setContent(dto.getContent());
        return notification;
    }

}
