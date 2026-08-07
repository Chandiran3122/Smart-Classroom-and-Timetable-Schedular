package com.smartclassroom.scheduler.service.ai;

import com.smartclassroom.scheduler.modules.admin.service.AnalyticsService;
import com.smartclassroom.scheduler.modules.ai.dto.*;
import com.smartclassroom.scheduler.modules.ai.entity.*;
import com.smartclassroom.scheduler.modules.ai.provider.*;
import com.smartclassroom.scheduler.modules.ai.rag.impl.InMemoryVectorStore;
import com.smartclassroom.scheduler.modules.ai.repository.*;
import com.smartclassroom.scheduler.modules.ai.service.impl.*;
import com.smartclassroom.scheduler.modules.ai.tool.*;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.notification.service.InAppNotificationService;
import com.smartclassroom.scheduler.modules.reporting.service.ReportService;
import com.smartclassroom.scheduler.modules.timetable.service.TimetableService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for Phase 23: Enterprise AI Assistant & Intelligent Copilot.
 */
@ExtendWith(MockitoExtension.class)
class AIAssistantServiceTest {

    @Mock private AIConversationRepository conversationRepository;
    @Mock private AIMessageRepository messageRepository;
    @Mock private AIPromptTemplateRepository promptTemplateRepository;
    @Mock private AITokenUsageRepository tokenUsageRepository;
    @Mock private ApplicationEventPublisher eventPublisher;

    @Mock private TimetableService timetableService;
    @Mock private AttendanceRepository attendanceRepository;
    @Mock private AnalyticsService analyticsService;
    @Mock private ReportService reportService;
    @Mock private InAppNotificationService inAppNotificationService;

    private AIAssistantServiceImpl aiAssistantService;
    private ConversationServiceImpl conversationService;
    private PromptServiceImpl promptService;
    private ProviderServiceImpl providerService;
    private ToolExecutionEngine toolExecutionEngine;

    @BeforeEach
    void setUp() {
        MockAIProvider mockProvider = new MockAIProvider();
        List<AIProvider> providers = List.of(mockProvider);
        ProviderRegistry registry = new ProviderRegistry(providers);
        ProviderFactory factory = new ProviderFactory(registry);

        conversationService = new ConversationServiceImpl(conversationRepository, messageRepository, eventPublisher);
        promptService = new PromptServiceImpl(promptTemplateRepository);
        InMemoryVectorStore vectorStore = new InMemoryVectorStore();
        ContextServiceImpl contextService = new ContextServiceImpl(promptService, vectorStore);
        UsageTrackingServiceImpl usageTrackingService = new UsageTrackingServiceImpl(tokenUsageRepository);

        aiAssistantService = new AIAssistantServiceImpl(
                conversationService, contextService, factory, usageTrackingService,
                conversationRepository, messageRepository, eventPublisher
        );
        providerService = new ProviderServiceImpl(registry);

        GetTimetableTool timetableTool = new GetTimetableTool(timetableService);
        GetAttendanceTool attendanceTool = new GetAttendanceTool(attendanceRepository);
        GetAnalyticsTool analyticsTool = new GetAnalyticsTool(analyticsService);
        GenerateReportTool reportTool = new GenerateReportTool(reportService);
        ViewNotificationsTool notificationsTool = new ViewNotificationsTool(inAppNotificationService);

        toolExecutionEngine = new ToolExecutionEngine(List.of(
                timetableTool, attendanceTool, analyticsTool, reportTool, notificationsTool
        ));
    }

    // ===== AIAssistantServiceImpl Tests =====

    @Test
    @DisplayName("Ask AI Generates Mock Completion Successfully")
    void shouldGenerateAICompletion() {
        String tenantId = "tenant-1";
        String userId = "user-1";

        when(conversationRepository.save(any())).thenAnswer(inv -> {
            AIConversationEntity entity = inv.getArgument(0);
            if (entity.getId() == null) entity.setId("conv-1");
            return entity;
        });

        AIRequest request = AIRequest.builder()
                .prompt("What is my current attendance?")
                .roleScope("STUDENT")
                .providerName("MOCK")
                .build();

        AIResponse response = aiAssistantService.askAI(tenantId, userId, request);

        assertNotNull(response);
        assertEquals("MOCK", response.getProviderName());
        assertTrue(response.getResponseMessage().contains("attendance"));
        assertTrue(response.getTotalTokens() > 0);
        verify(messageRepository, times(2)).save(any(AIMessageEntity.class));
    }

    // ===== ConversationServiceImpl Tests =====

    @Test
    @DisplayName("Start Conversation Session")
    void shouldStartConversation() {
        String tenantId = "tenant-1";
        String userId = "user-1";

        when(conversationRepository.save(any())).thenAnswer(inv -> {
            AIConversationEntity entity = inv.getArgument(0);
            entity.setId("conv-100");
            return entity;
        });

        ConversationResponse response = conversationService.startConversation(tenantId, userId, "FACULTY", "Faculty Assistance");

        assertNotNull(response);
        assertEquals("FACULTY", response.getRoleScope());
        assertEquals("Faculty Assistance", response.getTitle());
    }

    // ===== ProviderServiceImpl Tests =====

    @Test
    @DisplayName("Get Provider Status Lists Available Providers")
    void shouldGetProviderStatus() {
        ProviderStatusResponse status = providerService.getProviderStatus();

        assertNotNull(status);
        assertEquals("MOCK", status.getActiveProvider());
        assertFalse(status.getProviders().isEmpty());
    }

    // ===== ToolExecutionEngine Tests =====

    @Test
    @DisplayName("Execute Timetable Tool Successfully")
    void shouldExecuteTimetableTool() {
        String tenantId = "tenant-1";
        String userId = "user-1";
        when(timetableService.searchTimetables(eq(tenantId), any())).thenReturn(Collections.emptyList());

        Object result = toolExecutionEngine.executeTool("getTimetable", tenantId, userId, Collections.emptyMap());

        assertNotNull(result);
        verify(timetableService, times(1)).searchTimetables(eq(tenantId), any());
    }

    @Test
    @DisplayName("Execute Notifications Tool Successfully")
    void shouldExecuteNotificationsTool() {
        String tenantId = "tenant-1";
        String userId = "user-1";
        when(inAppNotificationService.getUnreadNotifications(userId)).thenReturn(Collections.emptyList());

        Object result = toolExecutionEngine.executeTool("viewNotifications", tenantId, userId, Collections.emptyMap());

        assertNotNull(result);
        verify(inAppNotificationService, times(1)).getUnreadNotifications(userId);
    }
}
