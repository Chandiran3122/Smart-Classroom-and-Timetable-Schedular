package com.smartclassroom.scheduler.modules.ai.tool;

import java.util.Map;

/**
 * Interface for AI function calling tools.
 * AI Tools invoke business services instead of directly accessing repositories.
 */
public interface AITool {
    String getToolName();
    String getDescription();
    Object execute(String tenantId, String userId, Map<String, Object> params);
}
