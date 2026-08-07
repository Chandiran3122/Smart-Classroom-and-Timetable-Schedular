package com.smartclassroom.scheduler.modules.analytics.service;

import com.smartclassroom.scheduler.modules.analytics.dto.PredictionHistoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service interface for querying historical prediction logs.
 */
public interface PredictionHistoryService {
    Page<PredictionHistoryResponse> getPredictionHistory(String tenantId, Pageable pageable);
}
