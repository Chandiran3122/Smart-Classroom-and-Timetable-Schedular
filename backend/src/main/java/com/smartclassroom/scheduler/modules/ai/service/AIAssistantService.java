package com.smartclassroom.scheduler.modules.ai.service;

import com.smartclassroom.scheduler.modules.ai.dto.AIRequest;
import com.smartclassroom.scheduler.modules.ai.dto.AIResponse;

/**
 * Core AI Assistant Service interface orchestrating AI completion generation.
 */
public interface AIAssistantService {
    AIResponse askAI(String tenantId, String userId, AIRequest request);
}
