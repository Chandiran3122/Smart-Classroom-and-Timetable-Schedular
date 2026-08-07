package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.TimetableGenerationResponse;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class TimetablePublishedEvent extends ApplicationEvent {
    private final String timetableId;
    private final TimetableGenerationResponse response;

    public TimetablePublishedEvent(Object source, String timetableId, TimetableGenerationResponse response) {
        super(source);
        this.timetableId = timetableId;
        this.response = response;
    }
}
