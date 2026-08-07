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
public class FacultyMutationStrategy implements MutationStrategy {

    private final RandomProvider randomProvider;

    public FacultyMutationStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public MutationType getType() {
        return MutationType.FACULTY;
    }

    @Override
    public int mutate(Chromosome chromosome, EvolutionConfig config, SchedulingContext context) {
        int mutatedCount = 0;
        for (Gene gene : chromosome.getGenes()) {
            if (randomProvider.nextDouble(config) < config.getMutationRate()) {
                List<String> faculties = context.getSubjectFacultyMapping().get(gene.getSubjectId());
                if (faculties != null && !faculties.isEmpty()) {
                    gene.setFacultyId(faculties.get(randomProvider.nextInt(faculties.size(), config)));
                    mutatedCount++;
                }
            }
        }
        return mutatedCount;
    }
}
