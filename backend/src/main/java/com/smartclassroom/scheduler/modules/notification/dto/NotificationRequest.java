package com.smartclassroom.scheduler.modules.notification.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Request DTO for sending a notification to one or multiple recipients.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationRequest {

    @NotBlank(message = "Notification type is required")
    private String notificationType; // TIMETABLE, ATTENDANCE, LEAVE, ANNOUNCEMENT, REPORT, SYSTEM

    @NotBlank(message = "Channel is required")
    private String channel; // EMAIL, SMS, PUSH, IN_APP

    private List<String> recipientIds;
    private String recipientType; // STUDENT, FACULTY, ADMIN

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Body is required")
    private String body;

    private String priority; // LOW, NORMAL, HIGH, URGENT
    private String templateId;
    private Map<String, String> placeholders;
    private LocalDateTime scheduledAt;
}
