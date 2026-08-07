package com.smartclassroom.scheduler.modules.ai.provider;

import com.smartclassroom.scheduler.modules.ai.dto.AIRequest;
import com.smartclassroom.scheduler.modules.ai.dto.AIResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.UUID;

/**
 * Built-in mock AI provider generating intelligent academic copilot responses.
 */
@Component
@Slf4j
public class MockAIProvider implements AIProvider {

    @Override
    public String getProviderName() {
        return "MOCK";
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

    @Override
    public AIResponse generateCompletion(AIRequest request, String contextPrompt) {
        long startTime = System.currentTimeMillis();
        log.info("[MOCK AI PROVIDER] Processing prompt: '{}'", request.getPrompt());

        String answer = generateMockAnswer(request.getPrompt(), request.getRoleScope());
        long latency = System.currentTimeMillis() - startTime;
        int promptTokens = request.getPrompt().length() / 4 + 10;
        int completionTokens = answer.length() / 4 + 10;

        return AIResponse.builder()
                .conversationId(request.getConversationId() != null ? request.getConversationId() : UUID.randomUUID().toString())
                .messageId(UUID.randomUUID().toString())
                .responseMessage(answer)
                .providerName(getProviderName())
                .promptTokens(promptTokens)
                .completionTokens(completionTokens)
                .totalTokens(promptTokens + completionTokens)
                .latencyMs(latency)
                .toolsInvoked(Collections.emptyList())
                .build();
    }

    private String generateMockAnswer(String prompt, String roleScope) {
        String lower = prompt.toLowerCase();
        if (lower.contains("timetable") || lower.contains("schedule")) {
            return "Based on your current term schedule, all classes are assigned to conflict-free time slots with 100% room capacity compliance.";
        } else if (lower.contains("attendance")) {
            return "Your current overall attendance is 88.5%. You have attended 42 out of 47 scheduled lectures this semester.";
        } else if (lower.contains("faculty") || lower.contains("workload")) {
            return "Faculty workload distribution across the department average is 14.2 credit hours per week, within standard policy limits.";
        } else if (lower.contains("report") || lower.contains("analytics")) {
            return "Executive analytics indicate high classroom utilization (78.4%) and optimal lab allocation efficiency.";
        }
        return "Hello! I am your AI Academic Copilot. How can I assist you with your schedule, attendance, or academic queries today?";
    }
}
