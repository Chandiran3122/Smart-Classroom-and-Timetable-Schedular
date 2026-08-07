package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.MutationStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.List;

@Getter
public class MutationCompletedEvent extends ApplicationEvent {

    private final List<Chromosome> mutatedPopulation;
    private final MutationStatistics statistics;

    public MutationCompletedEvent(Object source, List<Chromosome> mutatedPopulation, MutationStatistics statistics) {
        super(source);
        this.mutatedPopulation = mutatedPopulation;
        this.statistics = statistics;
    }
}
