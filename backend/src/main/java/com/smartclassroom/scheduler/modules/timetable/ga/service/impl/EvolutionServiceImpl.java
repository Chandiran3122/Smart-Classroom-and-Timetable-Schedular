package com.smartclassroom.scheduler.modules.timetable.ga.service.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.*;
import com.smartclassroom.scheduler.modules.timetable.ga.event.GenerationCompletedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.GaFitnessEvaluator;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.service.*;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Section 11 Pipeline:
 * Population -> Selection -> Crossover -> Mutation -> Repair -> Elitism Merge -> New Population
 */
@Service
public class EvolutionServiceImpl implements EvolutionService {

    private final PopulationService populationService;
    private final SelectionService selectionService;
    private final CrossoverService crossoverService;
    private final MutationService mutationService;
    private final RepairService repairService;
    private final GaFitnessEvaluator fitnessEvaluator;
    private final ApplicationEventPublisher eventPublisher;

    public EvolutionServiceImpl(PopulationService populationService,
                                SelectionService selectionService,
                                CrossoverService crossoverService,
                                MutationService mutationService,
                                RepairService repairService,
                                GaFitnessEvaluator fitnessEvaluator,
                                ApplicationEventPublisher eventPublisher) {
        this.populationService = populationService;
        this.selectionService = selectionService;
        this.crossoverService = crossoverService;
        this.mutationService = mutationService;
        this.repairService = repairService;
        this.fitnessEvaluator = fitnessEvaluator;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public GenerationResponse evolveNextGeneration(int generationNumber, List<Chromosome> currentPopulation, EvolutionConfig config, SchedulingContext context) {
        long genStart = System.currentTimeMillis();

        // 1. Sort current population descending by fitness
        List<Chromosome> sorted = new ArrayList<>(currentPopulation);
        sorted.sort(Comparator.comparingDouble(Chromosome::getFitness).reversed());

        // 2. Elitism Preservation
        int eliteCount = Math.min(config.getEffectiveEliteCount(), sorted.size());
        List<Chromosome> elites = new ArrayList<>();
        for (int i = 0; i < eliteCount; i++) {
            elites.add(sorted.get(i).deepCopy());
        }

        // 3. Selection
        int offspringNeeded = config.getPopulationSize() - eliteCount;
        List<Chromosome> selectedParents = selectionService.selectParents(sorted, offspringNeeded * 2, config.getSelectionType(), config);
        SelectionStatistics selStats = selectionService.getLastSelectionStatistics();

        // 4. Crossover
        List<Chromosome> offspring = crossoverService.createOffspring(selectedParents, offspringNeeded, config.getCrossoverType(), config, context);
        CrossoverStatistics xStats = crossoverService.getLastCrossoverStatistics();

        // 5. Mutation
        mutationService.applyMutation(offspring, config.getMutationType(), config, context);
        MutationStatistics mutStats = mutationService.getLastMutationStatistics();

        // Re-evaluate offspring fitness
        for (Chromosome child : offspring) {
            fitnessEvaluator.evaluate(child, context);
        }

        // 6. Repair
        repairService.repairPopulation(offspring, config.getRepairType(), config, context);
        RepairStatistics repStats = repairService.getLastRepairStatistics();

        // 7. Population Merge (Elites + Repaired Offspring)
        List<Chromosome> newPopulation = new ArrayList<>();
        newPopulation.addAll(elites);
        newPopulation.addAll(offspring);

        // Resize & Ensure integrity
        newPopulation = populationService.resizePopulation(newPopulation, config.getPopulationSize());

        // 8. Statistics & Event Publishing
        PopulationStatisticsResponse popStats = populationService.calculateStatistics(newPopulation);
        long totalGenTime = System.currentTimeMillis() - genStart;

        EvolutionStatistics evoStats = EvolutionStatistics.builder()
                .generationNumber(generationNumber)
                .elitePreservedCount(eliteCount)
                .selectionStats(selStats)
                .crossoverStats(xStats)
                .mutationStats(mutStats)
                .repairStats(repStats)
                .populationStats(popStats)
                .totalGenerationTimeMs(totalGenTime)
                .build();

        newPopulation.sort(Comparator.comparingDouble(Chromosome::getFitness).reversed());
        Chromosome bestChromosome = newPopulation.get(0);

        GenerationResponse response = GenerationResponse.builder()
                .generationNumber(generationNumber)
                .bestChromosome(bestChromosome)
                .statistics(evoStats)
                .population(newPopulation)
                .build();

        eventPublisher.publishEvent(new GenerationCompletedEvent(this, generationNumber, newPopulation, evoStats));
        return response;
    }
}
