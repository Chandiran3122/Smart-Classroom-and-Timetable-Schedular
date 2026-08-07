package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import com.smartclassroom.scheduler.modules.timetable.ga.enums.RepairType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RepairStatistics {
    private RepairType strategy;
    private int repairAttempts;
    private int repairedChromosomesCount;
    private int totalConflictsFixed;
    private long executionTimeMs;
}
