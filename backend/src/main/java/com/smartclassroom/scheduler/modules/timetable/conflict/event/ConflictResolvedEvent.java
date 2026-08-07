package com.smartclassroom.scheduler.modules.timetable.conflict.event;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.RepairResponseDto;
import lombok.Getter;

@Getter
public class ConflictResolvedEvent {
    private final String timetableId;
    private final RepairResponseDto response;

    public ConflictResolvedEvent(String timetableId, RepairResponseDto response) {
        this.timetableId = timetableId;
        this.response = response;
    }
}
