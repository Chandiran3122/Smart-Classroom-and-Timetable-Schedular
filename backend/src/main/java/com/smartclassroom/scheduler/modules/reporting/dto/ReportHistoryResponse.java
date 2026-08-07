package com.smartclassroom.scheduler.modules.reporting.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for a report archive entry (report history).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportHistoryResponse {
    private String id;
    private String reportName;
    private String reportType;
    private String exportFormat;
    private String generatedBy;
    private LocalDateTime generatedAt;
    private long fileSizeBytes;
    private int version;
}
