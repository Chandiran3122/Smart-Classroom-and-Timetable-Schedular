package com.smartclassroom.scheduler.modules.ai.controller;

import com.smartclassroom.scheduler.modules.ai.dto.*;
import com.smartclassroom.scheduler.modules.ai.entity.AIPromptTemplateEntity;
import com.smartclassroom.scheduler.modules.ai.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller exposing AI Assistant platform capabilities, conversation sessions, prompt execution, tools, and provider telemetry.
 */
@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
public class AIAssistantController {

    private final AIAssistantService aiAssistantService;
    private final ConversationService conversationService;
    private final PromptService promptService;
    private final ProviderService providerService;
    private final ToolExecutionService toolExecutionService;
    private final UsageTrackingService usageTrackingService;

    // ===== PROMPT COMPLETION =====

    /**
     * Submit a prompt to the AI Assistant.
     * POST /api/v1/ai/ask?tenantId=...&userId=...
     */
    @PostMapping("/ask")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<AIResponse> askAI(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @Valid @RequestBody AIRequest request) {
        return ResponseEntity.ok(aiAssistantService.askAI(tenantId, userId, request));
    }

    // ===== CONVERSATIONS =====

    /**
     * Start a new conversation session.
     * POST /api/v1/ai/conversations?tenantId=...&userId=...&roleScope=...&title=...
     */
    @PostMapping("/conversations")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<ConversationResponse> startConversation(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @RequestParam(defaultValue = "STUDENT") String roleScope,
            @RequestParam(defaultValue = "New Session") String title) {
        return ResponseEntity.ok(conversationService.startConversation(tenantId, userId, roleScope, title));
    }

    /**
     * Get paginated conversations for user.
     * GET /api/v1/ai/conversations/{userId}?tenantId=...&page=0&size=20
     */
    @GetMapping("/conversations/{userId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Page<ConversationResponse>> getUserConversations(
            @PathVariable String userId,
            @RequestParam String tenantId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(conversationService.getUserConversations(tenantId, userId, PageRequest.of(page, size)));
    }

    /**
     * Get conversation history with message list.
     * GET /api/v1/ai/conversations/history/{conversationId}
     */
    @GetMapping("/conversations/history/{conversationId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<ConversationHistoryResponse> getConversationHistory(@PathVariable String conversationId) {
        return ResponseEntity.ok(conversationService.getConversationHistory(conversationId));
    }

    /**
     * Delete conversation session.
     * DELETE /api/v1/ai/conversations/{conversationId}?tenantId=...
     */
    @DeleteMapping("/conversations/{conversationId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Void> deleteConversation(
            @PathVariable String conversationId,
            @RequestParam String tenantId) {
        conversationService.deleteConversation(tenantId, conversationId);
        return ResponseEntity.ok().build();
    }

    // ===== TOOLS & FUNCTION CALLING =====

    /**
     * Execute a function calling tool directly.
     * POST /api/v1/ai/tools/execute?toolName=...&tenantId=...&userId=...
     */
    @PostMapping("/tools/execute")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY')")
    public ResponseEntity<Object> executeTool(
            @RequestParam String toolName,
            @RequestParam String tenantId,
            @RequestParam String userId,
            @RequestBody Map<String, Object> params) {
        return ResponseEntity.ok(toolExecutionService.executeTool(toolName, tenantId, userId, params));
    }

    // ===== PROMPT TEMPLATES =====

    /**
     * List all prompt templates.
     * GET /api/v1/ai/prompts?tenantId=...
     */
    @GetMapping("/prompts")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<List<PromptTemplateResponse>> getPromptTemplates(@RequestParam String tenantId) {
        return ResponseEntity.ok(promptService.getPromptTemplates(tenantId));
    }

    /**
     * Create custom prompt template.
     * POST /api/v1/ai/prompts?tenantId=...&userId=...
     */
    @PostMapping("/prompts")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<PromptTemplateResponse> createTemplate(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @RequestBody AIPromptTemplateEntity template) {
        return ResponseEntity.ok(promptService.createTemplate(tenantId, userId, template));
    }

    // ===== PROVIDER & TELEMETRY =====

    /**
     * Get AI Provider availability & status.
     * GET /api/v1/ai/providers
     */
    @GetMapping("/providers")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ProviderStatusResponse> getProviderStatus() {
        return ResponseEntity.ok(providerService.getProviderStatus());
    }

    /**
     * Get token usage metrics & cost breakdown.
     * GET /api/v1/ai/usage?tenantId=...
     */
    @GetMapping("/usage")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<TokenUsageResponse> getTokenUsage(@RequestParam String tenantId) {
        return ResponseEntity.ok(usageTrackingService.getTenantTokenUsage(tenantId));
    }

    /**
     * AI Assistant health check endpoint.
     * GET /api/v1/ai/health
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> getHealth() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "activeProvider", "MOCK",
                "ragEngine", "InMemoryVectorStore",
                "toolsAvailable", List.of("getTimetable", "getAttendance", "getAnalytics", "generateReport", "viewNotifications")
        ));
    }
}
