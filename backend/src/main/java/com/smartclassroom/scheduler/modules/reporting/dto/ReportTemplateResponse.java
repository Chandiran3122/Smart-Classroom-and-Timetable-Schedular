package com.smartclassroom.scheduler.modules.reporting.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO for a report branding template.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportTemplateResponse {
    private String id;
    private String templateName;
    private String reportType;
    private String headerText;
    private String footerText;
    private String logoUrl;
    private String watermarkText;
    private boolean isDefault;
    private boolean isActive;
}
