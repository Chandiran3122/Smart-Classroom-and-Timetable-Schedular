package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.OptimizationRequest;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class OptimizationStartedEvent extends ApplicationEvent {
    private final String jobId;
    private final String timetableId;
    private final OptimizationRequest request;

    public OptimizationStartedEvent(Object source, String jobId, String timetableId, OptimizationRequest request) {
        super(source);
        this.jobId = jobId;
        this.timetableId = timetableId;
        this.request = request;
    }
}
