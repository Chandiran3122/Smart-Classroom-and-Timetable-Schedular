package com.smartclassroom.scheduler.modules.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentAnalyticsResponse {
    private long totalStudents;
    private Map<String, Long> enrollmentTrends; // Year/Term -> Count
    private Map<String, Long> departmentWiseStudents;
    private Map<String, Long> programWiseStudents;
    private Map<String, Long> attendanceDistribution; // Range (e.g. ">90%", "75-90%", "<75%") -> Count
    private long lowAttendanceStudentsCount;
    private Map<String, Long> leaveStatistics;
    private double graduationProgressPercentage;
}
