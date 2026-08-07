package com.smartclassroom.scheduler.modules.ai.provider;

import com.smartclassroom.scheduler.modules.ai.dto.AIRequest;
import com.smartclassroom.scheduler.modules.ai.dto.AIResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class GoogleGeminiProvider implements AIProvider {
    @Override public String getProviderName() { return "GEMINI"; }
    @Override public boolean isAvailable() { return false; }
    @Override
    public AIResponse generateCompletion(AIRequest request, String contextPrompt) {
        throw new UnsupportedOperationException("Google Gemini API key not configured");
    }
}
