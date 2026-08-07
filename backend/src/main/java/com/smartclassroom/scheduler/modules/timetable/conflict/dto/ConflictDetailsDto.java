package com.smartclassroom.scheduler.modules.timetable.conflict.dto;

import com.smartclassroom.scheduler.modules.timetable.conflict.enums.ConflictCategory;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.ConflictSeverityLevel;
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
public class ConflictDetailsDto {

    private String conflictId;
    private String timetableId;
    private ConflictCategory category;
    private ConflictSeverityLevel severity;
    private String code;
    private String description;
    private List<String> affectedEntityIds;
    private String dayOfWeek;
    private String timeSlotId;
    private List<RepairActionType> suggestedFixes;
}
