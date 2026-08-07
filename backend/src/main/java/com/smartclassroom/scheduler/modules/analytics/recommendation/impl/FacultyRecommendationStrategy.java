package com.smartclassroom.scheduler.modules.analytics.recommendation.impl;

import com.smartclassroom.scheduler.modules.analytics.dto.RecommendationResponse;
import com.smartclassroom.scheduler.modules.analytics.recommendation.RecommendationStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Recommendation strategy for faculty workload balancing, teaching schedule optimization, and substitute selection.
 */
@Component
@Slf4j
public class FacultyRecommendationStrategy implements RecommendationStrategy {

    @Override
    public String getRecipientType() {
        return "FACULTY";
    }

    @Override
    public List<RecommendationResponse> generateRecommendations(String tenantId, String recipientId, String category) {
        log.info("Generating faculty recommendations for recipientId={}", recipientId);
        return List.of(
                RecommendationResponse.builder()
                        .id(UUID.randomUUID().toString())
                        .recipientId(recipientId)
                        .recipientType("FACULTY")
                        .category("WORKLOAD_BALANCING")
                        .title("Rebalance Weekly Teaching Hours")
                        .description("Your Thursday schedule has 5 consecutive teaching hours. Swap slot 4 with Dr. Smith to reduce fatigue.")
                        .priorityScore(0.88)
                        .actionPlan(List.of("Request Slot Swap via Faculty Portal", "Confirm Lab Assistant Availability"))
                        .status("PROPOSED")
                        .createdAt(LocalDateTime.now())
                        .build()
        );
    }
}
