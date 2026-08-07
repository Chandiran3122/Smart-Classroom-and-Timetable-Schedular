package com.smartclassroom.scheduler.modules.analytics.recommendation.impl;

import com.smartclassroom.scheduler.modules.analytics.dto.RecommendationResponse;
import com.smartclassroom.scheduler.modules.analytics.recommendation.RecommendationStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Recommendation strategy for administrative room allocation, infrastructure planning, and timetable optimization.
 */
@Component
@Slf4j
public class AdminRecommendationStrategy implements RecommendationStrategy {

    @Override
    public String getRecipientType() {
        return "ADMIN";
    }

    @Override
    public List<RecommendationResponse> generateRecommendations(String tenantId, String recipientId, String category) {
        log.info("Generating admin recommendations for recipientId={}", recipientId);
        return List.of(
                RecommendationResponse.builder()
                        .id(UUID.randomUUID().toString())
                        .recipientId(recipientId)
                        .recipientType("ADMIN")
                        .category("ROOM_ALLOCATION")
                        .title("Optimize Lab 204 High-Peak Scheduling")
                        .description("Computer Lab 204 utilization is 94% between 10 AM and 2 PM. Reassign Section B to Lab 208 to prevent bottleneck.")
                        .priorityScore(0.95)
                        .actionPlan(List.of("Apply Automatic Reallocation", "Notify Affected Students and Faculty"))
                        .status("PROPOSED")
                        .createdAt(LocalDateTime.now())
                        .build()
        );
    }
}
