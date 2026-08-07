package com.smartclassroom.scheduler.modules.notification.service;

import com.smartclassroom.scheduler.modules.notification.dto.DeliveryStatusResponse;
import com.smartclassroom.scheduler.modules.notification.dto.NotificationHistoryResponse;

import java.util.List;

/**
 * Service interface for delivery status tracking and history inspection.
 */
public interface DeliveryTrackingService {
    DeliveryStatusResponse getDeliveryStatus(String notificationId);
    List<NotificationHistoryResponse> getNotificationHistory(String tenantId);
    void processFailedRetries(String tenantId);
}
