package com.smartclassroom.scheduler.modules.analytics.recommendation;

import com.smartclassroom.scheduler.modules.analytics.dto.RecommendationResponse;

import java.util.List;

/**
 * Strategy interface for generating role-targeted AI recommendations.
 */
public interface RecommendationStrategy {
    String getRecipientType();
    List<RecommendationResponse> generateRecommendations(String tenantId, String recipientId, String category);
}
