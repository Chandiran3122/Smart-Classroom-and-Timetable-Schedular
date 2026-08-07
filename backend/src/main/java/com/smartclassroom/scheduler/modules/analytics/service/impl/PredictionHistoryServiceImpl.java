package com.smartclassroom.scheduler.modules.analytics.service.impl;

import com.smartclassroom.scheduler.modules.analytics.dto.PredictionHistoryResponse;
import com.smartclassroom.scheduler.modules.analytics.repository.PredictionHistoryRepository;
import com.smartclassroom.scheduler.modules.analytics.service.PredictionHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service implementation for querying historical prediction logs.
 */
@Service
@RequiredArgsConstructor
public class PredictionHistoryServiceImpl implements PredictionHistoryService {

    private final PredictionHistoryRepository historyRepository;

    @Override
    @Transactional(readOnly = true)
    public Page<PredictionHistoryResponse> getPredictionHistory(String tenantId, Pageable pageable) {
        return historyRepository.findByTenantIdAndIsDeletedFalseOrderByCreatedAtDesc(tenantId, pageable)
                .map(p -> PredictionHistoryResponse.builder()
                        .id(p.getId())
                        .targetType(p.getTargetType())
                        .targetId(p.getTargetId())
                        .predictionScore(p.getPredictionScore())
                        .riskLevel(p.getRiskLevel())
                        .confidenceScore(p.getConfidenceScore())
                        .createdAt(p.getCreatedAt())
                        .build());
    }
}
