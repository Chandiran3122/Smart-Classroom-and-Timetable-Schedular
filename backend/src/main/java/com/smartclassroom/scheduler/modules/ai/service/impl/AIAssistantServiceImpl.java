package com.smartclassroom.scheduler.modules.ai.service.impl;

import com.smartclassroom.scheduler.modules.ai.dto.AIRequest;
import com.smartclassroom.scheduler.modules.ai.dto.AIResponse;
import com.smartclassroom.scheduler.modules.ai.dto.ConversationResponse;
import com.smartclassroom.scheduler.modules.ai.entity.AIConversationEntity;
import com.smartclassroom.scheduler.modules.ai.entity.AIMessageEntity;
import com.smartclassroom.scheduler.modules.ai.event.AIEvents.*;
import com.smartclassroom.scheduler.modules.ai.provider.AIProvider;
import com.smartclassroom.scheduler.modules.ai.provider.ProviderFactory;
import com.smartclassroom.scheduler.modules.ai.repository.AIConversationRepository;
import com.smartclassroom.scheduler.modules.ai.repository.AIMessageRepository;
import com.smartclassroom.scheduler.modules.ai.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Orchestrator service for processing AI prompts, executing tool functions, and storing conversation history.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AIAssistantServiceImpl implements AIAssistantService {

    private final ConversationService conversationService;
    private final ContextService contextService;
    private final ProviderFactory providerFactory;
    private final UsageTrackingService usageTrackingService;
    private final AIConversationRepository conversationRepository;
    private final AIMessageRepository messageRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public AIResponse askAI(String tenantId, String userId, AIRequest request) {
        log.info("AI request from user {} role={}: '{}'", userId, request.getRoleScope(), request.getPrompt());

        // 1. Resolve or create conversation session
        String convId = request.getConversationId();
        if (convId == null || convId.isBlank()) {
            ConversationResponse session = conversationService.startConversation(
                    tenantId, userId, request.getRoleScope(), request.getPrompt());
            convId = session.getId();
            request.setConversationId(convId);
        }

        // 2. Save user message
        AIMessageEntity userMsg = AIMessageEntity.builder()
                .id(UUID.randomUUID().toString())
                .conversationId(convId)
                .senderType("USER")
                .content(request.getPrompt())
                .build();
        messageRepository.save(userMsg);

        // 3. Build role & RAG context window
        String contextPrompt = contextService.buildContextWindow(
                tenantId, userId, request.getRoleScope(), request.getPrompt());

        // 4. Resolve Provider and generate completion
        AIProvider provider = providerFactory.getProviderOrDefault(request.getProviderName());
        AIResponse response = provider.generateCompletion(request, contextPrompt);

        // 5. Save assistant message
        AIMessageEntity assistantMsg = AIMessageEntity.builder()
                .id(UUID.randomUUID().toString())
                .conversationId(convId)
                .senderType("ASSISTANT")
                .content(response.getResponseMessage())
                .promptTokens(response.getPromptTokens())
                .completionTokens(response.getCompletionTokens())
                .latencyMs(response.getLatencyMs())
                .build();
        messageRepository.save(assistantMsg);

        // 6. Record usage & update session tokens
        usageTrackingService.recordUsage(tenantId, userId, provider.getProviderName(),
                response.getPromptTokens(), response.getCompletionTokens());

        conversationRepository.findById(convId).ifPresent(c -> {
            c.setTotalPromptTokens(c.getTotalPromptTokens() + response.getPromptTokens());
            c.setTotalCompletionTokens(c.getTotalCompletionTokens() + response.getCompletionTokens());
            conversationRepository.save(c);
        });

        // 7. Publish completion event
        eventPublisher.publishEvent(new PromptProcessedEvent(this, tenantId, convId, provider.getProviderName()));

        return response;
    }
}
