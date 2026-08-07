package com.smartclassroom.scheduler.modules.attendance.service;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceAnalyticsResponse;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceReportResponse;

import java.time.LocalDate;

public interface AttendanceAnalyticsService {

    AttendanceAnalyticsResponse getStudentAnalytics(String tenantId, String studentId);

    AttendanceReportResponse generateAttendanceReport(String tenantId, String filterType, String filterId, LocalDate startDate, LocalDate endDate);
}
