package com.smartclassroom.scheduler.modules.analytics.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity for tracking machine learning model metadata, versioning, accuracy, and activation status.
 */
@Entity
@Table(name = "ml_model_registry")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class MLModelRegistryEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "model_name", nullable = false)
    private String modelName;

    @Column(name = "target_type", nullable = false, length = 50)
    private String targetType;

    @Column(name = "model_version")
    private int modelVersion = 1;

    @Column(name = "accuracy_score")
    private double accuracyScore = 0.0;

    @Column(name = "f1_score")
    private double f1Score = 0.0;

    @Column(name = "is_active")
    private boolean isActive = true;

    @Column(name = "metadata_json", columnDefinition = "TEXT")
    private String metadataJson;

    @Column(name = "created_by", length = 36)
    private String createdBy;
}
