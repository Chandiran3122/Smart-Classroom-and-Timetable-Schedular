package com.smartclassroom.scheduler.modules.reporting.service;

import com.smartclassroom.scheduler.modules.reporting.dto.ReportHistoryResponse;

import java.util.List;

/**
 * Archive service for report history and version management.
 */
public interface ArchiveService {
    List<ReportHistoryResponse> getReportHistory(String tenantId);
    List<ReportHistoryResponse> getReportHistoryByType(String tenantId, String reportType);
    void archiveReport(String tenantId, String reportId);
    byte[] restoreReport(String tenantId, String reportId, String userId);
    void applyRetentionPolicy(String tenantId, int retentionDays);
}
