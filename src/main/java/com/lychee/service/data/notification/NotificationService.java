package com.lychee.service.data.notification;

import com.lychee.domain.notification.Notification;
import com.lychee.enums.EntityTypeEnum;
import com.lychee.enums.NotificationTypeEnum;

import java.util.List;

public interface NotificationService {

    Long getNotificationCount(Long targetId);

    Long getReadNotificationCount(Long targetId);

    Long getUnreadNotificationCount(Long targetId);

    Notification getNotificationById(Long id);

    List<Notification> getAllNotifications(Long targetId);

    List<Notification> getAllNotifications(Long targetId, Integer currentPage, Integer pageSize, Boolean isAsc);

    List<Notification> getReadNotifications(Long targetId, Integer currentPage, Integer pageSize);

    List<Notification> getUnreadNotifications(Long targetId, Integer currentPage, Integer pageSize);

    void addNotification(Notification notification);

    void deleteNotification(Long notificationId);

    void updateNotification(Notification notification);

    Notification get(Long senderId,
            Long receiverId,
            Long entityId,
            EntityTypeEnum entityType,
            NotificationTypeEnum type);
    void delete(Long senderId,
                Long receiverId,
                Long entityId,
                EntityTypeEnum entityType,
                NotificationTypeEnum type);

}
