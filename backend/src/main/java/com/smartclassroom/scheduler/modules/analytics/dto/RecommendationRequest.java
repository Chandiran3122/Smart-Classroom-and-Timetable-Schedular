package com.smartclassroom.scheduler.modules.analytics.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO for requesting AI recommendations for a specific recipient.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecommendationRequest {

    @NotBlank(message = "Recipient ID is required")
    private String recipientId;

    @NotBlank(message = "Recipient type is required")
    private String recipientType; // STUDENT, FACULTY, ADMIN, DEPT_HEAD

    private String category; // STUDY_PLAN, ATTENDANCE_RECOVERY, WORKLOAD_BALANCING, ROOM_ALLOCATION, INFRASTRUCTURE
}
