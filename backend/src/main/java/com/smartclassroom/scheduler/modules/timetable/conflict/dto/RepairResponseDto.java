package com.smartclassroom.scheduler.modules.timetable.conflict.dto;

import com.smartclassroom.scheduler.modules.timetable.conflict.enums.RepairActionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RepairResponseDto {

    private String timetableId;
    private boolean isSuccess;
    private int conflictsResolved;
    private int remainingConflicts;
    private RepairActionType actionTaken;
    private List<String> modifiedEntryIds;
    private String message;
}
