package com.smartclassroom.scheduler.modules.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for notification delivery tracking.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryStatusResponse {
    private String notificationId;
    private String channel;
    private String status;
    private int retryCount;
    private int maxRetries;
    private String failureReason;
    private LocalDateTime sentAt;
    private LocalDateTime deliveredAt;
}
