package com.smartclassroom.scheduler.modules.analytics.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity storing historical prediction outcomes, confidence scores, and XAI explanations.
 */
@Entity
@Table(name = "prediction_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PredictionHistoryEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "target_type", nullable = false, length = 50)
    private String targetType; // STUDENT_PERFORMANCE, ATTENDANCE, DROPOUT_RISK, WORKLOAD, ROOM_UTILIZATION, ENROLLMENT

    @Column(name = "target_id", nullable = false, length = 36)
    private String targetId;

    @Column(name = "model_id", length = 36)
    private String modelId;

    @Column(name = "prediction_score")
    private double predictionScore = 0.0;

    @Column(name = "risk_level", length = 20)
    private String riskLevel = "LOW"; // LOW, MEDIUM, HIGH, CRITICAL

    @Column(name = "confidence_score")
    private double confidenceScore = 0.0;

    @Column(name = "explanation_json", columnDefinition = "TEXT")
    private String explanationJson;
}
