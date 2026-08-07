package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.modules.admin.dto.*;
import com.smartclassroom.scheduler.modules.admin.service.*;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.faculty.entity.AuditLogEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class AdminAnalyticsController {

    private final DashboardService dashboardService;
    private final AnalyticsService analyticsService;
    private final StudentAnalyticsService studentAnalyticsService;
    private final FacultyAnalyticsService facultyAnalyticsService;
    private final AttendanceAnalyticsService attendanceAnalyticsService;
    private final TimetableAnalyticsService timetableAnalyticsService;
    private final InfrastructureAnalyticsService infrastructureAnalyticsService;
    private final AIAnalyticsService aiAnalyticsService;
    private final AuditDashboardService auditDashboardService;
    private final SystemHealthService systemHealthService;

    public AdminAnalyticsController(DashboardService dashboardService,
                                    AnalyticsService analyticsService,
                                    StudentAnalyticsService studentAnalyticsService,
                                    FacultyAnalyticsService facultyAnalyticsService,
                                    AttendanceAnalyticsService attendanceAnalyticsService,
                                    TimetableAnalyticsService timetableAnalyticsService,
                                    InfrastructureAnalyticsService infrastructureAnalyticsService,
                                    AIAnalyticsService aiAnalyticsService,
                                    AuditDashboardService auditDashboardService,
                                    SystemHealthService systemHealthService) {
        this.dashboardService = dashboardService;
        this.analyticsService = analyticsService;
        this.studentAnalyticsService = studentAnalyticsService;
        this.facultyAnalyticsService = facultyAnalyticsService;
        this.attendanceAnalyticsService = attendanceAnalyticsService;
        this.timetableAnalyticsService = timetableAnalyticsService;
        this.infrastructureAnalyticsService = infrastructureAnalyticsService;
        this.aiAnalyticsService = aiAnalyticsService;
        this.auditDashboardService = auditDashboardService;
        this.systemHealthService = systemHealthService;
    }

    private CustomUserDetails getPrincipal() {
        return (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardResponse> getDashboard() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(dashboardService.getAdminDashboard(user.getTenantId(), user.getId()));
    }

    @GetMapping("/analytics/summary")
    public ResponseEntity<AnalyticsSummaryResponse> getSummary() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(analyticsService.getAnalyticsSummary(user.getTenantId()));
    }

    @GetMapping("/analytics/students")
    public ResponseEntity<StudentAnalyticsResponse> getStudentAnalytics() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(studentAnalyticsService.getStudentAnalytics(user.getTenantId()));
    }

    @GetMapping("/analytics/faculty")
    public ResponseEntity<FacultyAnalyticsResponse> getFacultyAnalytics() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(facultyAnalyticsService.getFacultyAnalytics(user.getTenantId()));
    }

    @GetMapping("/analytics/attendance")
    public ResponseEntity<AttendanceAnalyticsResponse> getAttendanceAnalytics() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(attendanceAnalyticsService.getAttendanceAnalytics(user.getTenantId()));
    }

    @GetMapping("/analytics/timetable")
    public ResponseEntity<TimetableAnalyticsResponse> getTimetableAnalytics() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(timetableAnalyticsService.getTimetableAnalytics(user.getTenantId()));
    }

    @GetMapping("/analytics/infrastructure")
    public ResponseEntity<InfrastructureAnalyticsResponse> getInfrastructureAnalytics() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(infrastructureAnalyticsService.getInfrastructureAnalytics(user.getTenantId()));
    }

    @GetMapping("/analytics/ai")
    public ResponseEntity<AIAnalyticsResponse> getAIAnalytics() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(aiAnalyticsService.getAIAnalytics(user.getTenantId()));
    }

    @GetMapping("/analytics/kpi")
    public ResponseEntity<KPIResponse> getExecutiveKPIs() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(analyticsService.getExecutiveKPIs(user.getTenantId()));
    }

    @GetMapping("/audit")
    public ResponseEntity<List<AuditLogEntity>> getAuditLogs() {
        CustomUserDetails user = getPrincipal();
        return ResponseEntity.ok(auditDashboardService.getAuditFeeds(user.getTenantId()));
    }

    @GetMapping("/health")
    public ResponseEntity<SystemHealthResponse> getSystemHealth() {
        return ResponseEntity.ok(systemHealthService.getSystemHealth());
    }
}
