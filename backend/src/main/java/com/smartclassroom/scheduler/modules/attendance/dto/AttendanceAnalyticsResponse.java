package com.smartclassroom.scheduler.modules.attendance.dto;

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

    private double overallPercentage;
    private Map<String, Double> subjectPercentages; // Subject ID -> Percentage
    private Map<String, Double> monthlyPercentages; // Month -> Percentage
    private int totalClasses;
    private int presentCount;
    private int absentCount;
    private int lateCount;
    private int excusedCount;
}
