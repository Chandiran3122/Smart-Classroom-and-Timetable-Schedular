package com.smartclassroom.scheduler.modules.notification.service;

import com.smartclassroom.scheduler.modules.notification.dto.NotificationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Service interface for managing in-app notifications inbox.
 */
public interface InAppNotificationService {
    Page<NotificationResponse> getUserNotifications(String recipientId, Pageable pageable);
    List<NotificationResponse> getUnreadNotifications(String recipientId);
    long getUnreadCount(String recipientId);
    void markAsRead(String notificationId, String recipientId);
    void markAllAsRead(String recipientId);
    void deleteNotification(String notificationId, String recipientId);
}
