package com.smartclassroom.scheduler.modules.reporting.service;

import com.smartclassroom.scheduler.modules.reporting.dto.ScheduledReportResponse;
import com.smartclassroom.scheduler.modules.reporting.entity.ScheduledReportEntity;

import java.util.List;

/**
 * Scheduled report management service.
 */
public interface ScheduledReportService {
    List<ScheduledReportResponse> getScheduledReports(String tenantId);
    ScheduledReportResponse createSchedule(String tenantId, String userId, ScheduledReportEntity schedule);
    ScheduledReportResponse updateSchedule(String tenantId, String scheduleId, ScheduledReportEntity schedule);
    void deleteSchedule(String tenantId, String scheduleId);
    void executeScheduledReport(String scheduleId);
}
