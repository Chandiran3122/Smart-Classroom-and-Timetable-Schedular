package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkloadResponse {
    private String facultyId;
    private int maxWeeklyHours;
    private int minWeeklyHours;
    private int lectureHours;
    private int labHours;
    private int tutorialHours;
    private int extraHours;
    private int substituteHours;
    private int totalAssignedHours;
    private int remainingCapacity;
    private boolean isOverloaded;
    private Map<String, Integer> monthlyTrend; // Month -> Hours
}
