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
public class AttendanceAnalyticsResponse {
    private double overallAttendancePercentage;
    private Map<String, Double> departmentAttendance;
    private Map<String, Double> subjectAttendance;
    private Map<String, Double> facultyAttendance;
    private Map<String, Double> dailyTrends;
    private Map<String, Double> weeklyTrends;
    private Map<String, Double> monthlyTrends;
    private Map<String, Double> semesterTrends;
}
