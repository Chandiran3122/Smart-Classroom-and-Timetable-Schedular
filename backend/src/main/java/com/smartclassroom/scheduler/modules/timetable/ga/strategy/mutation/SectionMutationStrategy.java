package com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.MutationType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

@Component
public class SectionMutationStrategy implements MutationStrategy {

    private final RandomProvider randomProvider;

    public SectionMutationStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public MutationType getType() {
        return MutationType.SECTION;
    }

    @Override
    public int mutate(Chromosome chromosome, EvolutionConfig config, SchedulingContext context) {
        int mutatedCount = 0;
        for (Gene gene : chromosome.getGenes()) {
            if (randomProvider.nextDouble(config) < config.getMutationRate()) {
                gene.setSectionId(context.getSectionId());
                mutatedCount++;
            }
        }
        return mutatedCount;
    }
}
