package com.smartclassroom.scheduler.modules.analytics.service;

import com.smartclassroom.scheduler.modules.analytics.dto.RecommendationRequest;
import com.smartclassroom.scheduler.modules.analytics.dto.RecommendationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Service interface for recommendation generation and management.
 */
public interface RecommendationService {
    List<RecommendationResponse> generateRecommendations(String tenantId, RecommendationRequest request);
    Page<RecommendationResponse> getRecommendations(String tenantId, String recipientId, Pageable pageable);
    void updateRecommendationStatus(String tenantId, String recommendationId, String status);
}
