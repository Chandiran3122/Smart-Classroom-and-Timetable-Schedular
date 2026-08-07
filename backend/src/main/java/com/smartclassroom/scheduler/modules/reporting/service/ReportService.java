package com.smartclassroom.scheduler.modules.reporting.service;

import com.smartclassroom.scheduler.modules.reporting.dto.*;

/**
 * Core report generation service. Supports PDF, XLSX, CSV, JSON, XML, and HTML.
 */
public interface ReportService {
    ReportResponse generateReport(String tenantId, String userId, ReportRequest request);
    ReportPreviewResponse previewReport(String tenantId, ReportRequest request);
}
