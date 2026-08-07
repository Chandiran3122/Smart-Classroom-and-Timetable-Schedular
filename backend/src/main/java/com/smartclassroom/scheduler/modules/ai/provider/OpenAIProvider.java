package com.smartclassroom.scheduler.modules.ai.provider;

import com.smartclassroom.scheduler.modules.ai.dto.AIRequest;
import com.smartclassroom.scheduler.modules.ai.dto.AIResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OpenAIProvider implements AIProvider {
    @Override public String getProviderName() { return "OPENAI"; }
    @Override public boolean isAvailable() { return false; } // Configured via API key property
    @Override
    public AIResponse generateCompletion(AIRequest request, String contextPrompt) {
        throw new UnsupportedOperationException("OpenAI provider API key not configured");
    }
}
