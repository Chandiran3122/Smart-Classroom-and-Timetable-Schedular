package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.EvolutionStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.List;

@Getter
public class GenerationCompletedEvent extends ApplicationEvent {

    private final int generationNumber;
    private final List<Chromosome> population;
    private final EvolutionStatistics statistics;

    public GenerationCompletedEvent(Object source, int generationNumber, List<Chromosome> population, EvolutionStatistics statistics) {
        super(source);
        this.generationNumber = generationNumber;
        this.population = population;
        this.statistics = statistics;
    }
}
