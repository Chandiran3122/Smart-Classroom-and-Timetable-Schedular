package com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.MutationType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SubjectMutationStrategy implements MutationStrategy {

    private final RandomProvider randomProvider;

    public SubjectMutationStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public MutationType getType() {
        return MutationType.SUBJECT;
    }

    @Override
    public int mutate(Chromosome chromosome, EvolutionConfig config, SchedulingContext context) {
        int mutatedCount = 0;
        List<SchedulingContext.SubjectRequirement> reqs = context.getSubjectRequirements();
        if (reqs == null || reqs.isEmpty()) return 0;

        for (Gene gene : chromosome.getGenes()) {
            if (randomProvider.nextDouble(config) < config.getMutationRate()) {
                SchedulingContext.SubjectRequirement randomReq = reqs.get(randomProvider.nextInt(reqs.size(), config));
                gene.setSubjectId(randomReq.getSubjectId());
                mutatedCount++;
            }
        }
        return mutatedCount;
    }
}
