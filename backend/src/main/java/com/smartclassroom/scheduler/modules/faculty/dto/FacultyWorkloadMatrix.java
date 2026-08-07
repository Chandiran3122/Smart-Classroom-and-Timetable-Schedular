package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacultyWorkloadMatrix {

    private String facultyId;
    private String employeeCode;
    private int maxWeeklyHours;
    private int minWeeklyHours;
    private int currentAssignedHours;
    private int remainingCapacityHours;
    private boolean isOverloaded;
}
