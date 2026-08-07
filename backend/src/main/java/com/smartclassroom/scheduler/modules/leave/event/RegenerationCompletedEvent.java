package com.smartclassroom.scheduler.modules.leave.event;

import com.smartclassroom.scheduler.modules.leave.dto.DynamicRegenerationResponseDto;
import lombok.Getter;

@Getter
public class RegenerationCompletedEvent {
    private final String timetableId;
    private final DynamicRegenerationResponseDto response;

    public RegenerationCompletedEvent(String timetableId, DynamicRegenerationResponseDto response) {
        this.timetableId = timetableId;
        this.response = response;
    }
}
