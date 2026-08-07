package com.smartclassroom.scheduler.service.analytics;

import com.smartclassroom.scheduler.modules.analytics.dto.*;
import com.smartclassroom.scheduler.modules.analytics.entity.*;
import com.smartclassroom.scheduler.modules.analytics.feature.FeatureStore;
import com.smartclassroom.scheduler.modules.analytics.recommendation.impl.AdminRecommendationStrategy;
import com.smartclassroom.scheduler.modules.analytics.recommendation.impl.FacultyRecommendationStrategy;
import com.smartclassroom.scheduler.modules.analytics.recommendation.RecommendationEngine;
import com.smartclassroom.scheduler.modules.analytics.recommendation.impl.StudentRecommendationStrategy;
import com.smartclassroom.scheduler.modules.analytics.repository.*;
import com.smartclassroom.scheduler.modules.analytics.service.impl.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for Phase 24: Enterprise Predictive Analytics & Recommendation Engine.
 */
@ExtendWith(MockitoExtension.class)
class PredictiveAnalyticsServiceTest {

    @Mock private FeatureStore featureStore;
    @Mock private PredictionHistoryRepository predictionHistoryRepository;
    @Mock private RecommendationHistoryRepository recommendationHistoryRepository;
    @Mock private MLModelRegistryRepository modelRegistryRepository;
    @Mock private ApplicationEventPublisher eventPublisher;

    private PredictionServiceImpl predictionService;
    private RecommendationServiceImpl recommendationService;
    private ExplanationServiceImpl explanationService;
    private ModelRegistryServiceImpl modelRegistryService;

    @BeforeEach
    void setUp() {
        FeatureEngineeringServiceImpl featureEngineeringService = new FeatureEngineeringServiceImpl(featureStore);

        predictionService = new PredictionServiceImpl(featureEngineeringService, predictionHistoryRepository, eventPublisher);

        StudentRecommendationStrategy studentStrategy = new StudentRecommendationStrategy();
        FacultyRecommendationStrategy facultyStrategy = new FacultyRecommendationStrategy();
        AdminRecommendationStrategy adminStrategy = new AdminRecommendationStrategy();
        RecommendationEngine recommendationEngine = new RecommendationEngine(List.of(studentStrategy, facultyStrategy, adminStrategy));

        recommendationService = new RecommendationServiceImpl(recommendationEngine, recommendationHistoryRepository, eventPublisher);
        explanationService = new ExplanationServiceImpl(predictionHistoryRepository);
        modelRegistryService = new ModelRegistryServiceImpl(modelRegistryRepository, eventPublisher);
    }

    // ===== PredictionServiceImpl Tests =====

    @Test
    @DisplayName("Run Attendance Forecast Returns Valid PredictionResponse")
    void shouldRunAttendanceForecast() {
        String tenantId = "tenant-1";
        String studentId = "student-123";

        when(featureStore.extractFeatures(tenantId, "ATTENDANCE", studentId))
                .thenReturn(Map.of("attendanceCount", 30, "historicalAttendanceRate", 0.85));
        when(predictionHistoryRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        PredictionRequest request = PredictionRequest.builder()
                .targetType("ATTENDANCE")
                .targetId(studentId)
                .horizonDays(30)
                .build();

        PredictionResponse response = predictionService.predict(tenantId, request);

        assertNotNull(response);
        assertEquals("ATTENDANCE", response.getTargetType());
        assertEquals(studentId, response.getTargetId());
        assertEquals("LOW", response.getRiskLevel());
        assertTrue(response.getPredictionScore() > 0.0);
        verify(predictionHistoryRepository, times(1)).save(any(PredictionHistoryEntity.class));
    }

    // ===== RecommendationServiceImpl Tests =====

    @Test
    @DisplayName("Generate Student Recommendations Returns Proposed Actions")
    void shouldGenerateStudentRecommendations() {
        String tenantId = "tenant-1";
        String studentId = "student-123";

        when(recommendationHistoryRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        RecommendationRequest request = RecommendationRequest.builder()
                .recipientId(studentId)
                .recipientType("STUDENT")
                .category("ATTENDANCE_RECOVERY")
                .build();

        List<RecommendationResponse> recommendations = recommendationService.generateRecommendations(tenantId, request);

        assertNotNull(recommendations);
        assertFalse(recommendations.isEmpty());
        assertEquals("STUDENT", recommendations.get(0).getRecipientType());
        assertTrue(recommendations.get(0).getPriorityScore() > 0.80);
    }

    // ===== ExplanationServiceImpl Tests =====

    @Test
    @DisplayName("Get XAI Explanation Returns Feature Importance Weights")
    void shouldGetXAIExplanation() {
        String predId = "pred-100";
        PredictionHistoryEntity entity = PredictionHistoryEntity.builder()
                .targetType("STUDENT_PERFORMANCE")
                .riskLevel("LOW")
                .confidenceScore(0.88)
                .build();
        entity.setId(predId);

        when(predictionHistoryRepository.findById(predId)).thenReturn(Optional.of(entity));

        PredictionExplanationResponse explanation = explanationService.getExplanation(predId);

        assertNotNull(explanation);
        assertEquals(predId, explanation.getPredictionId());
        assertEquals(0.88, explanation.getConfidenceScore());
        assertTrue(explanation.getFeatureWeights().containsKey("HistoricalAttendanceRate"));
    }

    // ===== ModelRegistryServiceImpl Tests =====

    @Test
    @DisplayName("Get Model Registry Status Returns Registered Models")
    void shouldGetModelRegistryStatus() {
        String tenantId = "tenant-1";
        MLModelRegistryEntity model = MLModelRegistryEntity.builder()
                .modelName("Student-Risk-XGBoost-V1")
                .targetType("DROPOUT_RISK")
                .modelVersion(1)
                .accuracyScore(0.94)
                .f1Score(0.91)
                .isActive(true)
                .build();
        model.setId("m-1");

        when(modelRegistryRepository.findByTenantIdAndIsDeletedFalse(tenantId))
                .thenReturn(List.of(model));

        ModelStatusResponse status = modelRegistryService.getModelRegistryStatus(tenantId);

        assertNotNull(status);
        assertEquals(1, status.getModels().size());
        assertEquals("Student-Risk-XGBoost-V1", status.getModels().get(0).getModelName());
    }
}
