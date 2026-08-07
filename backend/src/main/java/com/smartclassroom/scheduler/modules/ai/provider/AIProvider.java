package com.smartclassroom.scheduler.modules.ai.provider;

import com.smartclassroom.scheduler.modules.ai.dto.AIRequest;
import com.smartclassroom.scheduler.modules.ai.dto.AIResponse;

/**
 * Unified provider interface for AI / LLM completion services.
 * Pluggable abstraction allowing OpenAI, Gemini, Claude, Ollama, etc. to be swapped dynamically.
 */
public interface AIProvider {
    String getProviderName();
    boolean isAvailable();
    AIResponse generateCompletion(AIRequest request, String contextPrompt);
}
