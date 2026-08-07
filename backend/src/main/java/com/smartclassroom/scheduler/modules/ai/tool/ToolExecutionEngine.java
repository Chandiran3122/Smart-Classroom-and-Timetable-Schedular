package com.smartclassroom.scheduler.modules.ai.tool;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

/**
 * Tool execution engine responsible for registering and dispatching AI tool function calls.
 */
@Component
@Slf4j
public class ToolExecutionEngine {

    private final Map<String, AITool> toolMap;

    public ToolExecutionEngine(List<AITool> tools) {
        this.toolMap = tools.stream()
                .collect(toMap(t -> t.getToolName().toLowerCase(), identity(), (t1, t2) -> t1));
    }

    public Optional<AITool> getTool(String name) {
        if (name == null) return Optional.empty();
        return Optional.ofNullable(toolMap.get(name.toLowerCase()));
    }

    public Object executeTool(String toolName, String tenantId, String userId, Map<String, Object> params) {
        log.info("Executing AI tool '{}' for user {}", toolName, userId);
        AITool tool = getTool(toolName)
                .orElseThrow(() -> new IllegalArgumentException("Unknown AI Tool: " + toolName));
        return tool.execute(tenantId, userId, params);
    }
}
