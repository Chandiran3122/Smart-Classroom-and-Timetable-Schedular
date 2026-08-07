package com.smartclassroom.scheduler.modules.ai.service.impl;

import com.smartclassroom.scheduler.modules.ai.service.ToolExecutionService;
import com.smartclassroom.scheduler.modules.ai.tool.ToolExecutionEngine;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Service implementation delegating tool calls to ToolExecutionEngine.
 */
@Service
@RequiredArgsConstructor
public class ToolExecutionServiceImpl implements ToolExecutionService {

    private final ToolExecutionEngine toolExecutionEngine;

    @Override
    public Object executeTool(String toolName, String tenantId, String userId, Map<String, Object> params) {
        return toolExecutionEngine.executeTool(toolName, tenantId, userId, params);
    }
}
