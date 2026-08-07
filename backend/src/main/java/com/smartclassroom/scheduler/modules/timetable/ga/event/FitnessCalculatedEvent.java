package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.model.FitnessResult;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class FitnessCalculatedEvent extends ApplicationEvent {
    private final String chromosomeId;
    private final FitnessResult result;

    public FitnessCalculatedEvent(Object source, String chromosomeId, FitnessResult result) {
        super(source);
        this.chromosomeId = chromosomeId;
        this.result = result;
    }
}
