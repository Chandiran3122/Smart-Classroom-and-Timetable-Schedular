package com.smartclassroom.scheduler.modules.leave.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DynamicRegenerationResponseDto {

    private String timetableId;
    private LocalDate targetDate;
    private boolean isSuccess;
    private int totalImpactedSessions;
    private int substitutesAssigned;
    private int roomsReassigned;
    private List<String> warnings;
    private String message;
}
