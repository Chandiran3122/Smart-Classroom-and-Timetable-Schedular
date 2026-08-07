package com.smartclassroom.scheduler.modules.reporting.service;

import com.smartclassroom.scheduler.modules.reporting.dto.ReportResponse;

/**
 * Executive report service for generating high-level KPI summary reports.
 */
public interface ExecutiveReportService {
    ReportResponse generateExecutiveSummaryReport(String tenantId, String userId, String exportFormat);
    ReportResponse generateAttendanceKPIReport(String tenantId, String userId, String exportFormat);
    ReportResponse generateFacultyKPIReport(String tenantId, String userId, String exportFormat);
    ReportResponse generateInfrastructureKPIReport(String tenantId, String userId, String exportFormat);
}
