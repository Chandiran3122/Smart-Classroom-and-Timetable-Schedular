package com.smartclassroom.scheduler.modules.ai.service;

import java.util.Map;

/**
 * Service interface wrapper for function calling tool execution.
 */
public interface ToolExecutionService {
    Object executeTool(String toolName, String tenantId, String userId, Map<String, Object> params);
}
