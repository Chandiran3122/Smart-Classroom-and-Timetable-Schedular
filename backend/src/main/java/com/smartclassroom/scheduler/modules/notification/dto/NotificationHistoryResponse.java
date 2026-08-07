package com.smartclassroom.scheduler.modules.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for paginated notification history entries.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationHistoryResponse {
    private String id;
    private String recipientId;
    private String notificationType;
    private String channel;
    private String title;
    private String status;
    private LocalDateTime createdAt;
}
