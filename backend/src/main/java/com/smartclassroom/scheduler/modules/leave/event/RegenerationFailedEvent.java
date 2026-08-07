package com.smartclassroom.scheduler.modules.leave.event;

import lombok.Getter;

@Getter
public class RegenerationFailedEvent {
    private final String timetableId;
    private final String errorMessage;

    public RegenerationFailedEvent(String timetableId, String errorMessage) {
        this.timetableId = timetableId;
        this.errorMessage = errorMessage;
    }
}
