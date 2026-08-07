package com.smartclassroom.scheduler.modules.timetable.ga.service.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.SelectionStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import com.smartclassroom.scheduler.modules.timetable.ga.event.SelectionCompletedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.service.SelectionService;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection.SelectionStrategy;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SelectionServiceImpl implements SelectionService {

    private final Map<SelectionType, SelectionStrategy> strategyMap;
    private final ApplicationEventPublisher eventPublisher;
    private SelectionStatistics lastStats;

    public SelectionServiceImpl(List<SelectionStrategy> strategies, ApplicationEventPublisher eventPublisher) {
        this.strategyMap = strategies.stream().collect(Collectors.toMap(SelectionStrategy::getType, s -> s));
        this.eventPublisher = eventPublisher;
    }

    @Override
    public List<Chromosome> selectParents(List<Chromosome> population, int selectCount, SelectionType type, EvolutionConfig config) {
        long start = System.currentTimeMillis();
        SelectionStrategy strategy = strategyMap.getOrDefault(type, strategyMap.get(SelectionType.TOURNAMENT));

        List<Chromosome> selected = strategy.select(population, selectCount, config);

        long time = System.currentTimeMillis() - start;
        double avgFitness = selected.stream().mapToDouble(Chromosome::getFitness).average().orElse(0.0);

        this.lastStats = SelectionStatistics.builder()
                .strategy(type)
                .parentsSelectedCount(selected.size())
                .avgSelectedFitness(avgFitness)
                .executionTimeMs(time)
                .build();

        eventPublisher.publishEvent(new SelectionCompletedEvent(this, selected, lastStats));
        return selected;
    }

    @Override
    public SelectionStatistics getLastSelectionStatistics() {
        return lastStats;
    }
}
