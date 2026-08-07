package com.smartclassroom.scheduler.modules.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Response DTO for ML Model Registry status and active models.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModelStatusResponse {
    private String activeProvider;
    private List<ModelInfoDto> models;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ModelInfoDto {
        private String modelId;
        private String modelName;
        private String targetType;
        private int version;
        private double accuracyScore;
        private double f1Score;
        private boolean isActive;
    }
}
