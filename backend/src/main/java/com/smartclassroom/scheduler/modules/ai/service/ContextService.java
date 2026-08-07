package com.smartclassroom.scheduler.modules.ai.service;

/**
 * Service interface for building role-based context windows and RAG document context.
 */
public interface ContextService {
    String buildContextWindow(String tenantId, String userId, String roleScope, String query);
}
