package com.smartclassroom.scheduler.modules.reporting.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity for managing report branding templates with header, footer, and logo.
 */
@Entity
@Table(name = "report_templates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ReportTemplateEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "template_name", nullable = false)
    private String templateName;

    @Column(name = "report_type", nullable = false, length = 100)
    private String reportType;

    @Column(name = "header_text", length = 500)
    private String headerText;

    @Column(name = "footer_text", length = 500)
    private String footerText;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "watermark_text", length = 255)
    private String watermarkText;

    @Column(name = "is_default")
    private boolean isDefault;

    @Column(name = "is_active")
    private boolean isActive = true;

    @Column(name = "created_by", length = 36)
    private String createdBy;
}
