package com.smartclassroom.scheduler.modules.reporting.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for a scheduled report configuration.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScheduledReportResponse {
    private String id;
    private String reportName;
    private String reportType;
    private String exportFormat;
    private String cronExpression;
    private LocalDateTime lastRunAt;
    private LocalDateTime nextRunAt;
    private boolean isActive;
}
