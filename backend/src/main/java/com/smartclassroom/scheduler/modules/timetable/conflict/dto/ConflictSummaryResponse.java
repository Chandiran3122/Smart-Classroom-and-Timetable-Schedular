package com.smartclassroom.scheduler.modules.timetable.conflict.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConflictSummaryResponse {

    private String timetableId;
    private int totalConflicts;
    private Map<String, Integer> categoryBreakdown;
    private Map<String, Integer> severityBreakdown;
    private double healthScore;
}
