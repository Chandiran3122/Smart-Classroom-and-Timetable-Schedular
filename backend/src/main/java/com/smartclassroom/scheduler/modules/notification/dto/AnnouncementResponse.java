package com.smartclassroom.scheduler.modules.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for broadcast announcements.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnnouncementResponse {
    private String id;
    private String title;
    private String body;
    private String targetScope;
    private String scopeId;
    private String priority;
    private boolean isPinned;
    private String publishedBy;
    private LocalDateTime publishedAt;
    private LocalDateTime expiresAt;
    private LocalDateTime createdAt;
}
