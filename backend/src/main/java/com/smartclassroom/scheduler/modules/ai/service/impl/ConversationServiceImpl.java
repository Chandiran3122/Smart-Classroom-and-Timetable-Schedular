package com.smartclassroom.scheduler.modules.ai.service.impl;

import com.smartclassroom.scheduler.modules.ai.dto.ConversationHistoryResponse;
import com.smartclassroom.scheduler.modules.ai.dto.ConversationHistoryResponse.MessageDto;
import com.smartclassroom.scheduler.modules.ai.dto.ConversationResponse;
import com.smartclassroom.scheduler.modules.ai.entity.AIConversationEntity;
import com.smartclassroom.scheduler.modules.ai.entity.AIMessageEntity;
import com.smartclassroom.scheduler.modules.ai.event.AIEvents.ConversationStartedEvent;
import com.smartclassroom.scheduler.modules.ai.repository.AIConversationRepository;
import com.smartclassroom.scheduler.modules.ai.repository.AIMessageRepository;
import com.smartclassroom.scheduler.modules.ai.service.ConversationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service implementation for conversation session management.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ConversationServiceImpl implements ConversationService {

    private final AIConversationRepository conversationRepository;
    private final AIMessageRepository messageRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public ConversationResponse startConversation(String tenantId, String userId, String roleScope, String title) {
        log.info("Starting new AI conversation for user {} with role {}", userId, roleScope);
        String id = UUID.randomUUID().toString();
        AIConversationEntity entity = AIConversationEntity.builder()
                .id(id)
                .tenantId(tenantId)
                .userId(userId)
                .roleScope(roleScope != null ? roleScope : "STUDENT")
                .title(title != null ? title : "New AI Session")
                .providerName("MOCK")
                .status("ACTIVE")
                .build();

        AIConversationEntity saved = conversationRepository.save(entity);
        eventPublisher.publishEvent(new ConversationStartedEvent(this, tenantId, id, userId));
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ConversationResponse> getUserConversations(String tenantId, String userId, Pageable pageable) {
        return conversationRepository.findByTenantIdAndUserIdAndIsDeletedFalseOrderByCreatedAtDesc(tenantId, userId, pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public ConversationHistoryResponse getConversationHistory(String conversationId) {
        AIConversationEntity conv = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation not found: " + conversationId));

        List<MessageDto> messages = messageRepository.findByConversationIdAndIsDeletedFalseOrderByCreatedAtAsc(conversationId).stream()
                .map(m -> MessageDto.builder()
                        .id(m.getId())
                        .senderType(m.getSenderType())
                        .content(m.getContent())
                        .promptTokens(m.getPromptTokens())
                        .completionTokens(m.getCompletionTokens())
                        .latencyMs(m.getLatencyMs())
                        .createdAt(m.getCreatedAt())
                        .build())
                .collect(Collectors.toList());

        return ConversationHistoryResponse.builder()
                .conversationId(conv.getId())
                .title(conv.getTitle())
                .roleScope(conv.getRoleScope())
                .messages(messages)
                .build();
    }

    @Override
    @Transactional
    public void deleteConversation(String tenantId, String conversationId) {
        conversationRepository.findById(conversationId)
                .filter(c -> c.getTenantId().equals(tenantId))
                .ifPresent(c -> {
                    c.setIsDeleted(true);
                    conversationRepository.save(c);
                });
    }

    private ConversationResponse toResponse(AIConversationEntity entity) {
        return ConversationResponse.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .roleScope(entity.getRoleScope())
                .title(entity.getTitle())
                .providerName(entity.getProviderName())
                .totalPromptTokens(entity.getTotalPromptTokens())
                .totalCompletionTokens(entity.getTotalCompletionTokens())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
