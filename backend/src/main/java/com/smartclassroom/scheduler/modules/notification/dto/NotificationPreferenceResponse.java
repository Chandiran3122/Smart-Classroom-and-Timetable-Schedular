package com.smartclassroom.scheduler.modules.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

/**
 * Response DTO for user notification preferences.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationPreferenceResponse {
    private String id;
    private String userId;
    private String channel;
    private boolean isEnabled;
    private LocalTime quietHoursStart;
    private LocalTime quietHoursEnd;
    private String languageCode;
}
