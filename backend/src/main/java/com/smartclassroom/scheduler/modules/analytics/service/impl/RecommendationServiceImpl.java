package com.smartclassroom.scheduler.modules.analytics.service.impl;

import com.smartclassroom.scheduler.modules.analytics.dto.RecommendationRequest;
import com.smartclassroom.scheduler.modules.analytics.dto.RecommendationResponse;
import com.smartclassroom.scheduler.modules.analytics.entity.RecommendationHistoryEntity;
import com.smartclassroom.scheduler.modules.analytics.event.PredictiveEvents.RecommendationGeneratedEvent;
import com.smartclassroom.scheduler.modules.analytics.recommendation.RecommendationEngine;
import com.smartclassroom.scheduler.modules.analytics.repository.RecommendationHistoryRepository;
import com.smartclassroom.scheduler.modules.analytics.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service implementation for recommendation generation, persistence, and status updates.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class RecommendationServiceImpl implements RecommendationService {

    private final RecommendationEngine recommendationEngine;
    private final RecommendationHistoryRepository historyRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public List<RecommendationResponse> generateRecommendations(String tenantId, RecommendationRequest request) {
        log.info("Generating recommendations for recipient {} type={}", request.getRecipientId(), request.getRecipientType());
        List<RecommendationResponse> recommendations = recommendationEngine.generate(
                tenantId, request.getRecipientId(), request.getRecipientType(), request.getCategory());

        // Save generated recommendations to history
        for (RecommendationResponse rec : recommendations) {
            RecommendationHistoryEntity entity = RecommendationHistoryEntity.builder()
                    .id(UUID.randomUUID().toString())
                    .tenantId(tenantId)
                    .recipientId(rec.getRecipientId())
                    .recipientType(rec.getRecipientType())
                    .category(rec.getCategory())
                    .title(rec.getTitle())
                    .description(rec.getDescription())
                    .priorityScore(rec.getPriorityScore())
                    .status("PROPOSED")
                    .build();
            historyRepository.save(entity);
        }

        eventPublisher.publishEvent(new RecommendationGeneratedEvent(this, tenantId, request.getRecipientId(), recommendations.size()));
        return recommendations;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RecommendationResponse> getRecommendations(String tenantId, String recipientId, Pageable pageable) {
        return historyRepository.findByTenantIdAndRecipientIdAndIsDeletedFalseOrderByPriorityScoreDescCreatedAtDesc(tenantId, recipientId, pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional
    public void updateRecommendationStatus(String tenantId, String recommendationId, String status) {
        historyRepository.findById(recommendationId)
                .filter(r -> r.getTenantId().equals(tenantId))
                .ifPresent(r -> {
                    r.setStatus(status);
                    historyRepository.save(r);
                });
    }

    private RecommendationResponse toResponse(RecommendationHistoryEntity entity) {
        return RecommendationResponse.builder()
                .id(entity.getId())
                .recipientId(entity.getRecipientId())
                .recipientType(entity.getRecipientType())
                .category(entity.getCategory())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .priorityScore(entity.getPriorityScore())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
