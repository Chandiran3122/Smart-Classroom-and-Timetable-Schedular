package com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.MutationType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class AdaptiveMutationStrategy implements MutationStrategy {

    private final SwapMutationStrategy swapMutation;
    private final RandomAssignmentMutationStrategy randomAssignmentMutation;

    public AdaptiveMutationStrategy(SwapMutationStrategy swapMutation, RandomAssignmentMutationStrategy randomAssignmentMutation) {
        this.swapMutation = swapMutation;
        this.randomAssignmentMutation = randomAssignmentMutation;
    }

    @Override
    public MutationType getType() {
        return MutationType.ADAPTIVE;
    }

    @Override
    public int mutate(Chromosome chromosome, EvolutionConfig config, SchedulingContext context) {
        if (chromosome.getHardViolations() > 0) {
            return randomAssignmentMutation.mutate(chromosome, config, context);
        } else {
            return swapMutation.mutate(chromosome, config, context);
        }
    }
}
