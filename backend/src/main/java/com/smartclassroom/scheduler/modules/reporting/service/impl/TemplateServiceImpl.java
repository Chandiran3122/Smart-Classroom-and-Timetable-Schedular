package com.smartclassroom.scheduler.modules.reporting.service.impl;

import com.smartclassroom.scheduler.modules.reporting.dto.ReportTemplateResponse;
import com.smartclassroom.scheduler.modules.reporting.entity.ReportTemplateEntity;
import com.smartclassroom.scheduler.modules.reporting.repository.ReportTemplateRepository;
import com.smartclassroom.scheduler.modules.reporting.service.TemplateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Template service implementation for managing branding configurations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TemplateServiceImpl implements TemplateService {

    private final ReportTemplateRepository templateRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ReportTemplateResponse> getTemplates(String tenantId) {
        return templateRepository.findByTenantIdAndIsDeletedFalse(tenantId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ReportTemplateResponse createTemplate(String tenantId, String userId, ReportTemplateEntity template) {
        template.setId(UUID.randomUUID().toString());
        template.setTenantId(tenantId);
        template.setCreatedBy(userId);
        template.setActive(true);
        return toResponse(templateRepository.save(template));
    }

    @Override
    @Transactional
    public ReportTemplateResponse updateTemplate(String tenantId, String templateId, ReportTemplateEntity updated) {
        return templateRepository.findById(templateId)
                .filter(t -> t.getTenantId().equals(tenantId))
                .map(t -> {
                    t.setTemplateName(updated.getTemplateName());
                    t.setHeaderText(updated.getHeaderText());
                    t.setFooterText(updated.getFooterText());
                    t.setLogoUrl(updated.getLogoUrl());
                    t.setWatermarkText(updated.getWatermarkText());
                    return toResponse(templateRepository.save(t));
                })
                .orElseThrow(() -> new RuntimeException("Template not found: " + templateId));
    }

    @Override
    @Transactional
    public void deleteTemplate(String tenantId, String templateId) {
        templateRepository.findById(templateId)
                .filter(t -> t.getTenantId().equals(tenantId))
                .ifPresent(t -> {
                    t.setIsDeleted(true);
                    templateRepository.save(t);
                });
    }

    private ReportTemplateResponse toResponse(ReportTemplateEntity e) {
        return ReportTemplateResponse.builder()
                .id(e.getId())
                .templateName(e.getTemplateName())
                .reportType(e.getReportType())
                .headerText(e.getHeaderText())
                .footerText(e.getFooterText())
                .logoUrl(e.getLogoUrl())
                .watermarkText(e.getWatermarkText())
                .isDefault(e.isDefault())
                .isActive(e.isActive())
                .build();
    }
}
