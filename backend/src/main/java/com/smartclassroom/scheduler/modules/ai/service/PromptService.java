package com.smartclassroom.scheduler.modules.ai.service;

import com.smartclassroom.scheduler.modules.ai.dto.PromptTemplateResponse;
import com.smartclassroom.scheduler.modules.ai.entity.AIPromptTemplateEntity;

import java.util.List;

/**
 * Service interface for prompt template management.
 */
public interface PromptService {
    List<PromptTemplateResponse> getPromptTemplates(String tenantId);
    PromptTemplateResponse createTemplate(String tenantId, String userId, AIPromptTemplateEntity template);
    String buildSystemPrompt(String tenantId, String roleScope);
}
