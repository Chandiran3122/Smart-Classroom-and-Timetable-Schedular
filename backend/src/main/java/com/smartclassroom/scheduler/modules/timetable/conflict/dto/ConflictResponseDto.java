package com.smartclassroom.scheduler.modules.timetable.conflict.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConflictResponseDto {

    private String timetableId;
    private boolean isClean;
    private int totalConflictsCount;
    private int criticalCount;
    private int highCount;
    private int mediumCount;
    private int lowCount;
    private List<ConflictDetailsDto> conflicts;
}
