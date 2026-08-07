package com.smartclassroom.scheduler.modules.reporting.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO for an export job result.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExportResponse {
    private String exportId;
    private String reportType;
    private String exportFormat;
    private String status; // COMPLETED, PENDING, FAILED
    private long fileSizeBytes;
    private String downloadUrl;
}
