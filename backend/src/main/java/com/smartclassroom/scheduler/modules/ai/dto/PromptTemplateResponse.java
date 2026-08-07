package com.smartclassroom.scheduler.modules.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO for prompt template configuration.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PromptTemplateResponse {
    private String id;
    private String templateName;
    private String roleScope;
    private String templateBody;
    private int promptVersion;
    private boolean isActive;
}
