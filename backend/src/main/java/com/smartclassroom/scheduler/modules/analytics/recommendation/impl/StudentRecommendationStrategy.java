package com.smartclassroom.scheduler.modules.analytics.recommendation.impl;

import com.smartclassroom.scheduler.modules.analytics.dto.RecommendationResponse;
import com.smartclassroom.scheduler.modules.analytics.recommendation.RecommendationStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Recommendation strategy for student study plans, attendance recovery, and exam preparation.
 */
@Component
@Slf4j
public class StudentRecommendationStrategy implements RecommendationStrategy {

    @Override
    public String getRecipientType() {
        return "STUDENT";
    }

    @Override
    public List<RecommendationResponse> generateRecommendations(String tenantId, String recipientId, String category) {
        log.info("Generating student recommendations for recipientId={}", recipientId);
        return List.of(
                RecommendationResponse.builder()
                        .id(UUID.randomUUID().toString())
                        .recipientId(recipientId)
                        .recipientType("STUDENT")
                        .category("ATTENDANCE_RECOVERY")
                        .title("Attend Next 3 Computer Networks Classes")
                        .description("Your current attendance in CS301 is 72.5%. Attending the upcoming 3 lectures will restore your exam eligibility above 75%.")
                        .priorityScore(0.92)
                        .actionPlan(List.of("Review Lecture 14 Notes", "Attend Tuesday 10:00 AM Slot", "Attend Thursday 11:30 AM Slot"))
                        .status("PROPOSED")
                        .createdAt(LocalDateTime.now())
                        .build(),
                RecommendationResponse.builder()
                        .id(UUID.randomUUID().toString())
                        .recipientId(recipientId)
                        .recipientType("STUDENT")
                        .category("STUDY_PLAN")
                        .title("Focus Topic Revision: Database Normalization")
                        .description("Analytics identify a 15% lower performance in relational schema design. Scheduled 45-min revision recommended.")
                        .priorityScore(0.85)
                        .actionPlan(List.of("Complete Practice Sheet #4", "Watch Module 3 Video Summary"))
                        .status("PROPOSED")
                        .createdAt(LocalDateTime.now())
                        .build()
        );
    }
}
