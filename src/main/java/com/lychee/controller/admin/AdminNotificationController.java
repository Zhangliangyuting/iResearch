package com.lychee.controller.admin;

import com.lychee.dto.notification.AdminAddNotificationDTO;
import com.lychee.dto.notification.AdminUpdateNotificationDTO;
import com.lychee.result.Result;
import com.lychee.service.business.notification.NotificationBusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/notification")
@RequiredArgsConstructor
public class AdminNotificationController {

    private final NotificationBusinessService notificationBusinessService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('sys-notification:info:any')")
    public ResponseEntity<Result> getNotification(
            @RequestParam(value = "currentPage", defaultValue = "1") Integer currentPage,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "isAsc", defaultValue = "false") Boolean isAsc
    ){

        return notificationBusinessService.getNotification(currentPage, pageSize, isAsc);
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('sys-notification:publish:any')")
    public ResponseEntity<Result> publishNotification(
            @Validated @RequestBody AdminAddNotificationDTO dto
            ){

        return notificationBusinessService.publishNotification(dto);
    }

    @PutMapping
    @PreAuthorize("hasAnyAuthority('sys-notification:modify:any')")
    public ResponseEntity<Result> modifyNotification(
            @Validated @RequestBody AdminUpdateNotificationDTO dto
            ){

        return notificationBusinessService.modifyNotification(dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('sys-notification:delete:any')")
    public ResponseEntity<Result> deleteNotification(
            @PathVariable("id") Long id
    ){

        return notificationBusinessService.deleteNotification(id);
    }
}
