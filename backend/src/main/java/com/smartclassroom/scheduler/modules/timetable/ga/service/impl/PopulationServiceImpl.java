package com.smartclassroom.scheduler.modules.timetable.ga.service.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.PopulationStatisticsResponse;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.InitializationType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.service.PopulationService;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.initialization.PopulationInitializationStrategy;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PopulationServiceImpl implements PopulationService {

    private final Map<InitializationType, PopulationInitializationStrategy> strategyMap;

    public PopulationServiceImpl(List<PopulationInitializationStrategy> strategies) {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(PopulationInitializationStrategy::getType, s -> s));
    }

    @Override
    public List<Chromosome> initializePopulation(int populationSize, InitializationType type, SchedulingContext context, EvolutionConfig config) {
        PopulationInitializationStrategy strategy = strategyMap.getOrDefault(type, strategyMap.get(InitializationType.RANDOM));
        return strategy.initialize(populationSize, context, config);
    }

    @Override
    public List<Chromosome> removeDuplicates(List<Chromosome> population) {
        Set<String> seen = new HashSet<>();
        List<Chromosome> unique = new ArrayList<>();
        for (Chromosome c : population) {
            String key = c.getGenes().stream()
                    .map(g -> g.getSubjectId() + ":" + g.getDayOfWeek() + ":" + g.getTimeSlotId() + ":" + g.getRoomId())
                    .collect(Collectors.joining("|"));
            if (seen.add(key)) {
                unique.add(c);
            }
        }
        return unique;
    }

    @Override
    public List<Chromosome> resizePopulation(List<Chromosome> population, int targetSize) {
        List<Chromosome> sorted = new ArrayList<>(population);
        sorted.sort((c1, c2) -> Double.compare(c2.getFitness(), c1.getFitness()));
        if (sorted.size() > targetSize) {
            return new ArrayList<>(sorted.subList(0, targetSize));
        }
        return sorted;
    }

    @Override
    public double calculateDiversityScore(List<Chromosome> population) {
        if (population == null || population.size() <= 1) return 1.0;
        Set<Double> distinctFitnessScores = population.stream()
                .map(Chromosome::getFitness)
                .collect(Collectors.toSet());
        return (double) distinctFitnessScores.size() / population.size();
    }

    @Override
    public PopulationStatisticsResponse calculateStatistics(List<Chromosome> population) {
        if (population == null || population.isEmpty()) {
            return PopulationStatisticsResponse.builder().build();
        }

        double bestFitness = population.stream().mapToDouble(Chromosome::getFitness).max().orElse(0.0);
        double avgFitness = population.stream().mapToDouble(Chromosome::getFitness).average().orElse(0.0);
        double worstFitness = population.stream().mapToDouble(Chromosome::getFitness).min().orElse(0.0);

        int minHard = population.stream().mapToInt(Chromosome::getHardViolations).min().orElse(0);
        int avgHard = (int) Math.round(population.stream().mapToInt(Chromosome::getHardViolations).average().orElse(0.0));

        int minSoft = population.stream().mapToInt(Chromosome::getSoftPenalty).min().orElse(0);
        int avgSoft = (int) Math.round(population.stream().mapToInt(Chromosome::getSoftPenalty).average().orElse(0.0));

        int feasibleCount = (int) population.stream().filter(Chromosome::isFeasible).count();
        double diversity = calculateDiversityScore(population);

        return PopulationStatisticsResponse.builder()
                .populationSize(population.size())
                .bestFitness(bestFitness)
                .avgFitness(avgFitness)
                .worstFitness(worstFitness)
                .minHardViolations(minHard)
                .avgHardViolations(avgHard)
                .minSoftPenalty(minSoft)
                .avgSoftPenalty(avgSoft)
                .feasibleCount(feasibleCount)
                .diversityScore(diversity)
                .build();
    }
}
