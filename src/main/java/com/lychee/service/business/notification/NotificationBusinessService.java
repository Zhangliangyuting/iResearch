package com.lychee.service.business.notification;

import com.lychee.dto.notification.AdminAddNotificationDTO;
import com.lychee.dto.notification.AdminUpdateNotificationDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface NotificationBusinessService {

    ResponseEntity<Result> isUnreadNotification();

    ResponseEntity<Result> getNotification(Integer currentPage, Integer pageSize, Boolean isAsc);

    ResponseEntity<Result> publishNotification(AdminAddNotificationDTO dto);

    ResponseEntity<Result> modifyNotification(AdminUpdateNotificationDTO dto);

    ResponseEntity<Result> deleteNotification(Long id);

    ResponseEntity<Result> getAllMyNotification(Integer currentPage, Integer pageSize, Boolean isAsc);

    ResponseEntity<Result> getMyUnreadNotification(Integer currentPage, Integer pageSize);

    ResponseEntity<Result> getMyReadNotification(Integer currentPage, Integer pageSize);

    ResponseEntity<Result> readNotification(Long id);

    ResponseEntity<Result> readAllNotification();
}
