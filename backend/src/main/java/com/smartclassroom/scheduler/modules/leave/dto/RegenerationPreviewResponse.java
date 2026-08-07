package com.smartclassroom.scheduler.modules.leave.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegenerationPreviewResponse {

    private String timetableId;
    private boolean hasConflicts;
    private int totalReassignedSlots;
    private ImpactAnalysisResponse impact;
    private List<String> changeLogs;
}
