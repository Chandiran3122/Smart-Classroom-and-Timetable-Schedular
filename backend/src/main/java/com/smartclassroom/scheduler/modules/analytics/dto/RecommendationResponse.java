package com.smartclassroom.scheduler.modules.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Response DTO containing recommendation details and action plan.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecommendationResponse {
    private String id;
    private String recipientId;
    private String recipientType;
    private String category;
    private String title;
    private String description;
    private double priorityScore;
    private List<String> actionPlan;
    private String status;
    private LocalDateTime createdAt;
}
