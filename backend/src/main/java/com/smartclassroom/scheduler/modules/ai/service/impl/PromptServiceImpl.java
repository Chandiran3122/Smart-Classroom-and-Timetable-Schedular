package com.smartclassroom.scheduler.modules.ai.service.impl;

import com.smartclassroom.scheduler.modules.ai.dto.PromptTemplateResponse;
import com.smartclassroom.scheduler.modules.ai.entity.AIPromptTemplateEntity;
import com.smartclassroom.scheduler.modules.ai.repository.AIPromptTemplateRepository;
import com.smartclassroom.scheduler.modules.ai.service.PromptService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service implementation for prompt template CRUD and role-based prompt generation.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PromptServiceImpl implements PromptService {

    private final AIPromptTemplateRepository promptTemplateRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PromptTemplateResponse> getPromptTemplates(String tenantId) {
        return promptTemplateRepository.findByTenantIdAndIsDeletedFalse(tenantId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PromptTemplateResponse createTemplate(String tenantId, String userId, AIPromptTemplateEntity template) {
        template.setId(UUID.randomUUID().toString());
        template.setTenantId(tenantId);
        template.setCreatedBy(userId);
        template.setActive(true);
        return toResponse(promptTemplateRepository.save(template));
    }

    @Override
    @Transactional(readOnly = true)
    public String buildSystemPrompt(String tenantId, String roleScope) {
        return promptTemplateRepository.findByTenantIdAndRoleScopeAndIsActiveTrueAndIsDeletedFalse(tenantId, roleScope)
                .map(AIPromptTemplateEntity::getTemplateBody)
                .orElseGet(() -> getDefaultSystemPrompt(roleScope));
    }

    private String getDefaultSystemPrompt(String roleScope) {
        return switch (roleScope != null ? roleScope.toUpperCase() : "STUDENT") {
            case "FACULTY" -> "You are an AI Academic Copilot assisting Faculty with class schedules, student attendance summaries, and workload analysis.";
            case "ADMIN" -> "You are an AI ERP Administrator Copilot assisting with system analytics, room utilization, and executive KPI reporting.";
            case "DEPT_HEAD" -> "You are an AI Department Copilot assisting Department Heads with curriculum distribution and workload balance.";
            default -> "You are an AI Student Assistant providing schedule information, attendance status, and course details.";
        };
    }

    private PromptTemplateResponse toResponse(AIPromptTemplateEntity entity) {
        return PromptTemplateResponse.builder()
                .id(entity.getId())
                .templateName(entity.getTemplateName())
                .roleScope(entity.getRoleScope())
                .templateBody(entity.getTemplateBody())
                .promptVersion(entity.getPromptVersion())
                .isActive(entity.isActive())
                .build();
    }
}
