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
public class FacultyAnalyticsResponse {
    private long totalFaculty;
    private Map<String, Long> departmentDistribution;
    private double averageWeeklyTeachingHours;
    private double averageWeeklyLabHours;
    private Map<String, Long> leaveStatistics;
    private Map<String, Long> substituteStatistics;
    private double facultyUtilizationPercentage;
}
