package com.smartclassroom.scheduler.modules.timetable.ga.service.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.CrossoverStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.CrossoverType;
import com.smartclassroom.scheduler.modules.timetable.ga.event.CrossoverCompletedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import com.smartclassroom.scheduler.modules.timetable.ga.service.CrossoverService;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.crossover.CrossoverStrategy;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CrossoverServiceImpl implements CrossoverService {

    private final Map<CrossoverType, CrossoverStrategy> strategyMap;
    private final RandomProvider randomProvider;
    private final ApplicationEventPublisher eventPublisher;
    private CrossoverStatistics lastStats;

    public CrossoverServiceImpl(List<CrossoverStrategy> strategies, RandomProvider randomProvider, ApplicationEventPublisher eventPublisher) {
        this.strategyMap = strategies.stream().collect(Collectors.toMap(CrossoverStrategy::getType, s -> s));
        this.randomProvider = randomProvider;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public List<Chromosome> createOffspring(List<Chromosome> parents, int targetOffspringCount, CrossoverType type, EvolutionConfig config, SchedulingContext context) {
        long start = System.currentTimeMillis();
        CrossoverStrategy strategy = strategyMap.getOrDefault(type, strategyMap.get(CrossoverType.UNIFORM));

        List<Chromosome> offspring = new ArrayList<>();
        int attempts = 0;
        int successes = 0;

        if (parents == null || parents.isEmpty()) return offspring;

        while (offspring.size() < targetOffspringCount) {
            attempts++;
            Chromosome p1 = parents.get(randomProvider.nextInt(parents.size(), config));
            Chromosome p2 = parents.get(randomProvider.nextInt(parents.size(), config));

            Chromosome child = strategy.crossover(p1, p2, config, context);
            offspring.add(child);
            successes++;
        }

        long time = System.currentTimeMillis() - start;
        this.lastStats = CrossoverStatistics.builder()
                .strategy(type)
                .crossoverAttempts(attempts)
                .crossoverSuccesses(successes)
                .executionTimeMs(time)
                .build();

        eventPublisher.publishEvent(new CrossoverCompletedEvent(this, offspring, lastStats));
        return offspring;
    }

    @Override
    public CrossoverStatistics getLastCrossoverStatistics() {
        return lastStats;
    }
}
