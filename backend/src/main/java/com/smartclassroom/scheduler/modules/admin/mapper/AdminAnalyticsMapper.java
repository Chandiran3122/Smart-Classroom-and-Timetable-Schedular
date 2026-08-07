package com.smartclassroom.scheduler.modules.admin.mapper;

import com.smartclassroom.scheduler.modules.admin.dto.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class AdminAnalyticsMapper {

    public AdminDashboardResponse toDashboardResponse(
            long todayClasses, double attendancePct, long leaveCount, double roomUtil,
            String aiStatus, long pendingApprovals, long conflictAlerts,
            List<RecentActivityDto> recentActivities, List<String> systemNotifications,
            List<String> quickActions, KPIResponse kpis) {
        return AdminDashboardResponse.builder()
                .todayClassesCount(todayClasses)
                .todayAttendancePercentage(attendancePct)
                .facultyOnLeaveCount(leaveCount)
                .roomUtilizationPercentage(roomUtil)
                .aiSchedulingStatus(aiStatus)
                .pendingApprovalsCount(pendingApprovals)
                .conflictAlertsCount(conflictAlerts)
                .recentActivities(recentActivities)
                .systemNotifications(systemNotifications)
                .quickActions(quickActions)
                .executiveKPIs(kpis)
                .build();
    }

    public AnalyticsSummaryResponse toSummaryResponse(
            long totalStudents, long totalFaculty, long totalRooms, double overallAttendance,
            double avgOptScore, double uptimePct, String activeAcademicYear) {
        return AnalyticsSummaryResponse.builder()
                .totalStudents(totalStudents)
                .totalFaculty(totalFaculty)
                .totalRooms(totalRooms)
                .overallAttendancePercentage(overallAttendance)
                .averageTimetableOptimizationScore(avgOptScore)
                .systemUptimePercentage(uptimePct)
                .activeAcademicYear(activeAcademicYear)
                .build();
    }
}
