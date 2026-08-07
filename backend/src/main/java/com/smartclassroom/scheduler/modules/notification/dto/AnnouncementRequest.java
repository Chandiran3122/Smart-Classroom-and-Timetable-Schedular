package com.smartclassroom.scheduler.modules.notification.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Request DTO for creating/broadcasting an announcement.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnnouncementRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Body is required")
    private String body;

    @NotBlank(message = "Target scope is required")
    private String targetScope; // UNIVERSITY, DEPARTMENT, PROGRAM, SECTION, FACULTY_ONLY, STUDENT_ONLY

    private String scopeId;
    private String priority; // LOW, NORMAL, HIGH, URGENT
    private boolean isPinned;
    private LocalDateTime expiresAt;
}
