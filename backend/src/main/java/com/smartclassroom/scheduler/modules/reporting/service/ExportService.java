package com.smartclassroom.scheduler.modules.reporting.service;

import com.smartclassroom.scheduler.modules.reporting.dto.ExportResponse;
import com.smartclassroom.scheduler.modules.reporting.dto.ReportRequest;

/**
 * Export service for format conversion and download management.
 */
public interface ExportService {
    ExportResponse exportReport(String tenantId, String userId, ReportRequest request);
    byte[] downloadReport(String tenantId, String reportId, String userId);
}
