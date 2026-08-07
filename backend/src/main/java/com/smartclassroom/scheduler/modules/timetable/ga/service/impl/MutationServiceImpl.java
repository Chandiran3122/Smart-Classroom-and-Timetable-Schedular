package com.smartclassroom.scheduler.modules.timetable.ga.service.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.MutationStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.MutationType;
import com.smartclassroom.scheduler.modules.timetable.ga.event.MutationCompletedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.service.MutationService;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation.MutationStrategy;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MutationServiceImpl implements MutationService {

    private final Map<MutationType, MutationStrategy> strategyMap;
    private final ApplicationEventPublisher eventPublisher;
    private MutationStatistics lastStats;

    public MutationServiceImpl(List<MutationStrategy> strategies, ApplicationEventPublisher eventPublisher) {
        this.strategyMap = strategies.stream().collect(Collectors.toMap(MutationStrategy::getType, s -> s));
        this.eventPublisher = eventPublisher;
    }

    @Override
    public int applyMutation(List<Chromosome> population, MutationType type, EvolutionConfig config, SchedulingContext context) {
        long start = System.currentTimeMillis();
        MutationStrategy strategy = strategyMap.getOrDefault(type, strategyMap.get(MutationType.ADAPTIVE));

        int totalMutatedGenes = 0;
        int attempts = population.size();

        for (Chromosome chromosome : population) {
            totalMutatedGenes += strategy.mutate(chromosome, config, context);
        }

        long time = System.currentTimeMillis() - start;
        this.lastStats = MutationStatistics.builder()
                .strategy(type)
                .mutationAttempts(attempts)
                .genesMutatedCount(totalMutatedGenes)
                .effectiveMutationRate(config != null ? config.getMutationRate() : 0.10)
                .executionTimeMs(time)
                .build();

        eventPublisher.publishEvent(new MutationCompletedEvent(this, population, lastStats));
        return totalMutatedGenes;
    }

    @Override
    public MutationStatistics getLastMutationStatistics() {
        return lastStats;
    }
}
