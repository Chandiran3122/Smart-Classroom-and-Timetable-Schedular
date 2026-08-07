package com.smartclassroom.scheduler.modules.faculty.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkloadOptimization {
    private String recommendedWeeklyMaxHours;
    private boolean fatigueRisk;
    private List<String> mitigationSuggestions; // e.g. ["Swap Friday last period slot", "Reduce administrative tasks by 2 hours"]
}
