package com.smartclassroom.scheduler.modules.notification.service;

import com.smartclassroom.scheduler.modules.notification.dto.NotificationRequest;
import com.smartclassroom.scheduler.modules.notification.dto.NotificationResponse;

import java.util.List;

/**
 * Core notification service interface for dispatching notifications across channels.
 */
public interface NotificationService {
    List<NotificationResponse> sendNotification(String tenantId, String senderUserId, NotificationRequest request);
    NotificationResponse retryNotification(String tenantId, String notificationId);
}
