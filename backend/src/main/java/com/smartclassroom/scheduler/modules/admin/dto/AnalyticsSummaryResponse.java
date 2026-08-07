package com.smartclassroom.scheduler.modules.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalyticsSummaryResponse {
    private long totalStudents;
    private long totalFaculty;
    private long totalRooms;
    private double overallAttendancePercentage;
    private double averageTimetableOptimizationScore;
    private double systemUptimePercentage;
    private String activeAcademicYear;
}
