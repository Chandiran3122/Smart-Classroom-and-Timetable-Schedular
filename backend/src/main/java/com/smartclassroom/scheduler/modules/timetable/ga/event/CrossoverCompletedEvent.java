package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.CrossoverStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.List;

@Getter
public class CrossoverCompletedEvent extends ApplicationEvent {

    private final List<Chromosome> offspring;
    private final CrossoverStatistics statistics;

    public CrossoverCompletedEvent(Object source, List<Chromosome> offspring, CrossoverStatistics statistics) {
        super(source);
        this.offspring = offspring;
        this.statistics = statistics;
    }
}
