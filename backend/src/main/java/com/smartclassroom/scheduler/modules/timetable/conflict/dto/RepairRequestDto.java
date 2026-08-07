package com.smartclassroom.scheduler.modules.timetable.conflict.dto;

import com.smartclassroom.scheduler.modules.timetable.conflict.enums.RepairActionType;
import com.smartclassroom.scheduler.modules.timetable.conflict.enums.ResolutionStrategyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RepairRequestDto {

    private String timetableId;
    private String conflictId;
    private ResolutionStrategyType strategy;
    private RepairActionType preferredAction;
    private String targetEntryId;
    private String replacementRoomId;
    private String replacementFacultyId;
    private String replacementSlotId;
}
