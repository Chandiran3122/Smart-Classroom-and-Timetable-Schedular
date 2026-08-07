package com.smartclassroom.scheduler.modules.reporting.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO for report HTML preview output.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportPreviewResponse {
    private String reportType;
    private String htmlContent;
    private int estimatedPageCount;
}
