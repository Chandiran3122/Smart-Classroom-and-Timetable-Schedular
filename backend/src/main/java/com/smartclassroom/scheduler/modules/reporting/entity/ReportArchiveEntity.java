package com.smartclassroom.scheduler.modules.reporting.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity for storing generated report metadata and binary content.
 */
@Entity
@Table(name = "report_archive")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ReportArchiveEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "report_name", nullable = false)
    private String reportName;

    @Column(name = "report_type", nullable = false, length = 100)
    private String reportType;

    @Column(name = "export_format", nullable = false, length = 20)
    private String exportFormat;

    @Column(name = "filters_json", columnDefinition = "TEXT")
    private String filtersJson;

    @Column(name = "generated_by", nullable = false, length = 36)
    private String generatedBy;

    @Column(name = "file_size_bytes")
    private long fileSizeBytes;

    @Lob
    @Column(name = "report_data")
    private byte[] reportData;

    @Column(name = "report_version")
    private int reportVersion = 1;
}
