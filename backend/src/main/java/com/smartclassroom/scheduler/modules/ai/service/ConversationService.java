package com.smartclassroom.scheduler.modules.ai.service;

import com.smartclassroom.scheduler.modules.ai.dto.ConversationHistoryResponse;
import com.smartclassroom.scheduler.modules.ai.dto.ConversationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service interface for conversation session lifecycle and history retrieval.
 */
public interface ConversationService {
    ConversationResponse startConversation(String tenantId, String userId, String roleScope, String title);
    Page<ConversationResponse> getUserConversations(String tenantId, String userId, Pageable pageable);
    ConversationHistoryResponse getConversationHistory(String conversationId);
    void deleteConversation(String tenantId, String conversationId);
}
