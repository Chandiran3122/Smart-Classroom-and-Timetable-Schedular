package com.smartclassroom.scheduler.modules.timetable.conflict.event;

import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ConflictResponseDto;
import lombok.Getter;
import org.springframework.context.ApplicationEventPublisher;

@Getter
public class ConflictDetectedEvent {
    private final String timetableId;
    private final ConflictResponseDto response;

    public ConflictDetectedEvent(String timetableId, ConflictResponseDto response) {
        this.timetableId = timetableId;
        this.response = response;
    }
}
