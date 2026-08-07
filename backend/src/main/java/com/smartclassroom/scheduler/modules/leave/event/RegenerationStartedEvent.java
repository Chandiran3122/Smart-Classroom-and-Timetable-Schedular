package com.smartclassroom.scheduler.modules.leave.event;

import lombok.Getter;

import java.time.LocalDate;

@Getter
public class RegenerationStartedEvent {
    private final String timetableId;
    private final LocalDate targetDate;

    public RegenerationStartedEvent(String timetableId, LocalDate targetDate) {
        this.timetableId = timetableId;
        this.targetDate = targetDate;
    }
}
