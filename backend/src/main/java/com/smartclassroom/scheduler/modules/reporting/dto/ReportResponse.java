package com.smartclassroom.scheduler.modules.reporting.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for a generated report including metadata and binary content.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportResponse {
    private String reportId;
    private String reportName;
    private String reportType;
    private String exportFormat;
    private String generatedBy;
    private LocalDateTime generatedAt;
    private long fileSizeBytes;
    private String contentType;
    private byte[] content;
}
