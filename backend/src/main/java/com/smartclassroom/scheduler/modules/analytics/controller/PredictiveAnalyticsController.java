package com.smartclassroom.scheduler.modules.analytics.controller;

import com.smartclassroom.scheduler.modules.analytics.dto.*;
import com.smartclassroom.scheduler.modules.analytics.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller exposing predictive analytics forecasting, explainable AI explanations, AI recommendations, and ML model registry management.
 */
@RestController
@RequestMapping("/api/v1/predictive")
@RequiredArgsConstructor
public class PredictiveAnalyticsController {

    private final PredictionService predictionService;
    private final RecommendationService recommendationService;
    private final PredictionHistoryService predictionHistoryService;
    private final ExplanationService explanationService;
    private final ModelRegistryService modelRegistryService;

    // ===== PREDICTIONS =====

    /**
     * Execute a predictive forecast.
     * POST /api/v1/predictive/predict?tenantId=...
     */
    @PostMapping("/predict")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY')")
    public ResponseEntity<PredictionResponse> predict(
            @RequestParam String tenantId,
            @Valid @RequestBody PredictionRequest request) {
        return ResponseEntity.ok(predictionService.predict(tenantId, request));
    }

    /**
     * Get prediction history logs.
     * GET /api/v1/predictive/history?tenantId=...&page=0&size=20
     */
    @GetMapping("/history")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<Page<PredictionHistoryResponse>> getPredictionHistory(
            @RequestParam String tenantId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(predictionHistoryService.getPredictionHistory(tenantId, PageRequest.of(page, size)));
    }

    /**
     * Get Explainable AI (XAI) feature weights and decision trace for a prediction.
     * GET /api/v1/predictive/explanation/{predictionId}
     */
    @GetMapping("/explanation/{predictionId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY')")
    public ResponseEntity<PredictionExplanationResponse> getExplanation(@PathVariable String predictionId) {
        return ResponseEntity.ok(explanationService.getExplanation(predictionId));
    }

    // ===== RECOMMENDATIONS =====

    /**
     * Generate AI recommendations for recipient.
     * POST /api/v1/predictive/recommendations?tenantId=...
     */
    @PostMapping("/recommendations")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<List<RecommendationResponse>> generateRecommendations(
            @RequestParam String tenantId,
            @Valid @RequestBody RecommendationRequest request) {
        return ResponseEntity.ok(recommendationService.generateRecommendations(tenantId, request));
    }

    /**
     * Get paginated recommendations for recipient.
     * GET /api/v1/predictive/recommendations/{recipientId}?tenantId=...&page=0&size=20
     */
    @GetMapping("/recommendations/{recipientId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Page<RecommendationResponse>> getRecommendations(
            @PathVariable String recipientId,
            @RequestParam String tenantId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(recommendationService.getRecommendations(tenantId, recipientId, PageRequest.of(page, size)));
    }

    /**
     * Update recommendation status (ACCEPTED, REJECTED, COMPLETED).
     * PUT /api/v1/predictive/recommendations/{recommendationId}/status?tenantId=...&status=ACCEPTED
     */
    @PutMapping("/recommendations/{recommendationId}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Void> updateRecommendationStatus(
            @PathVariable String recommendationId,
            @RequestParam String tenantId,
            @RequestParam String status) {
        recommendationService.updateRecommendationStatus(tenantId, recommendationId, status);
        return ResponseEntity.ok().build();
    }

    // ===== MODEL REGISTRY =====

    /**
     * Get ML Model Registry status and active models.
     * GET /api/v1/predictive/models?tenantId=...
     */
    @GetMapping("/models")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ModelStatusResponse> getModelStatus(@RequestParam String tenantId) {
        return ResponseEntity.ok(modelRegistryService.getModelRegistryStatus(tenantId));
    }

    /**
     * Activate a model version in registry.
     * POST /api/v1/predictive/models/activate/{modelId}?tenantId=...
     */
    @PostMapping("/models/activate/{modelId}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<Void> activateModel(
            @PathVariable String modelId,
            @RequestParam String tenantId) {
        modelRegistryService.activateModel(tenantId, modelId);
        return ResponseEntity.ok().build();
    }
}
