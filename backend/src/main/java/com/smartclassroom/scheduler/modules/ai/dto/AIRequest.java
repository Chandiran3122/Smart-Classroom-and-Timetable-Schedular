package com.smartclassroom.scheduler.modules.ai.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Request DTO for submitting a prompt to the AI Assistant.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIRequest {

    private String conversationId;

    @NotBlank(message = "Prompt is required")
    private String prompt;

    private String providerName; // MOCK, OPENAI, AZURE_OPENAI, GEMINI, CLAUDE, OLLAMA
    private String roleScope;    // STUDENT, FACULTY, ADMIN, DEPT_HEAD, ACADEMIC_OFFICE
    private boolean enableTools;
    private Map<String, Object> parameters;
}
