package com.smartclassroom.scheduler.modules.admin.dto;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyTimetableResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminDashboardResponse {
    private long todayClassesCount;
    private double todayAttendancePercentage;
    private long facultyOnLeaveCount;
    private double roomUtilizationPercentage;
    private String aiSchedulingStatus; // IDLE, GENERATING, OPTIMIZED, FAILED
    private long pendingApprovalsCount;
    private long conflictAlertsCount;
    private List<RecentActivityDto> recentActivities;
    private List<String> systemNotifications;
    private List<String> quickActions;
    private KPIResponse executiveKPIs;
}
