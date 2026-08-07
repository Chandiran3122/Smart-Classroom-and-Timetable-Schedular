package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.OptimizationResultResponse;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class OptimizationCompletedEvent extends ApplicationEvent {
    private final String jobId;
    private final OptimizationResultResponse result;

    public OptimizationCompletedEvent(Object source, String jobId, OptimizationResultResponse result) {
        super(source);
        this.jobId = jobId;
        this.result = result;
    }
}
