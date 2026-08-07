package com.smartclassroom.scheduler.modules.timetable.ga.service.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.RepairStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.RepairType;
import com.smartclassroom.scheduler.modules.timetable.ga.event.RepairCompletedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.service.RepairService;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.repair.RepairStrategy;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RepairServiceImpl implements RepairService {

    private final Map<RepairType, RepairStrategy> strategyMap;
    private final ApplicationEventPublisher eventPublisher;
    private RepairStatistics lastStats;

    public RepairServiceImpl(List<RepairStrategy> strategies, ApplicationEventPublisher eventPublisher) {
        this.strategyMap = strategies.stream().collect(Collectors.toMap(RepairStrategy::getType, s -> s));
        this.eventPublisher = eventPublisher;
    }

    @Override
    public int repairPopulation(List<Chromosome> population, RepairType type, EvolutionConfig config, SchedulingContext context) {
        long start = System.currentTimeMillis();
        RepairStrategy strategy = strategyMap.getOrDefault(type, strategyMap.get(RepairType.ALL_CONFLICTS));

        int totalFixed = 0;
        int repairedCount = 0;
        int attempts = population.size();

        for (Chromosome c : population) {
            if (!c.isFeasible() || c.getHardViolations() > 0) {
                int fixed = strategy.repair(c, config, context);
                if (fixed > 0) {
                    repairedCount++;
                    totalFixed += fixed;
                }
            }
        }

        long time = System.currentTimeMillis() - start;
        this.lastStats = RepairStatistics.builder()
                .strategy(type)
                .repairAttempts(attempts)
                .repairedChromosomesCount(repairedCount)
                .totalConflictsFixed(totalFixed)
                .executionTimeMs(time)
                .build();

        eventPublisher.publishEvent(new RepairCompletedEvent(this, population, lastStats));
        return totalFixed;
    }

    @Override
    public RepairStatistics getLastRepairStatistics() {
        return lastStats;
    }
}
