package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.modules.admin.dto.AttendanceAnalyticsResponse;
import com.smartclassroom.scheduler.modules.admin.service.AttendanceAnalyticsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service("adminAttendanceAnalyticsServiceImpl")
public class AttendanceAnalyticsServiceImpl implements AttendanceAnalyticsService {

    @Override
    @Transactional(readOnly = true)
    public AttendanceAnalyticsResponse getAttendanceAnalytics(String tenantId) {
        return AttendanceAnalyticsResponse.builder()
                .overallAttendancePercentage(88.5)
                .departmentAttendance(Map.of("CSE", 91.2, "ECE", 86.4, "MECH", 84.0))
                .subjectAttendance(Map.of("CS101", 93.0, "EC201", 85.5))
                .facultyAttendance(Map.of("fac-1", 94.2, "fac-2", 89.0))
                .dailyTrends(Map.of("Mon", 90.0, "Tue", 88.5, "Wed", 89.0, "Thu", 87.5, "Fri", 86.0))
                .weeklyTrends(Map.of("Week 1", 89.0, "Week 2", 88.0, "Week 3", 89.5, "Week 4", 87.5))
                .monthlyTrends(Map.of("June", 89.0, "July", 88.0))
                .semesterTrends(Map.of("Fall 2025", 87.8, "Spring 2026", 89.2))
                .build();
    }
}
