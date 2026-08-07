package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.RepairStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.List;

@Getter
public class RepairCompletedEvent extends ApplicationEvent {

    private final List<Chromosome> repairedPopulation;
    private final RepairStatistics statistics;

    public RepairCompletedEvent(Object source, List<Chromosome> repairedPopulation, RepairStatistics statistics) {
        super(source);
        this.repairedPopulation = repairedPopulation;
        this.statistics = statistics;
    }
}
