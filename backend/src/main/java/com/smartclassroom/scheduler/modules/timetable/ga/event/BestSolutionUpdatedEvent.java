package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class BestSolutionUpdatedEvent extends ApplicationEvent {
    private final String jobId;
    private final int generationNumber;
    private final Chromosome bestChromosome;

    public BestSolutionUpdatedEvent(Object source, String jobId, int generationNumber, Chromosome bestChromosome) {
        super(source);
        this.jobId = jobId;
        this.generationNumber = generationNumber;
        this.bestChromosome = bestChromosome;
    }
}
