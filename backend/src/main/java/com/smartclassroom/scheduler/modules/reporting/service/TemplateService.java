package com.smartclassroom.scheduler.modules.reporting.service;

import com.smartclassroom.scheduler.modules.reporting.dto.ReportTemplateResponse;
import com.smartclassroom.scheduler.modules.reporting.entity.ReportTemplateEntity;

import java.util.List;

/**
 * Template management service for branding configuration.
 */
public interface TemplateService {
    List<ReportTemplateResponse> getTemplates(String tenantId);
    ReportTemplateResponse createTemplate(String tenantId, String userId, ReportTemplateEntity template);
    ReportTemplateResponse updateTemplate(String tenantId, String templateId, ReportTemplateEntity template);
    void deleteTemplate(String tenantId, String templateId);
}
