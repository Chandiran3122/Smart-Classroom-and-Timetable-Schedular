package com.smartclassroom.scheduler.modules.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Response DTO listing available AI providers and their status.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderStatusResponse {
    private String activeProvider;
    private List<ProviderInfoDto> providers;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ProviderInfoDto {
        private String name;
        private boolean isAvailable;
        private boolean isDefault;
        private String description;
    }
}
