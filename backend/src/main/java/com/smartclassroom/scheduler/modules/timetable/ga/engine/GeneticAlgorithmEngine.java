package com.smartclassroom.scheduler.modules.timetable.ga.engine;

import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.GaFitnessEvaluator;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.operator.CrossoverOperator;
import com.smartclassroom.scheduler.modules.timetable.ga.operator.MutationOperator;
import com.smartclassroom.scheduler.modules.timetable.ga.operator.SelectionOperator;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.util.*;

/**
 * Core Genetic Algorithm Execution Engine that initializes populations,
 * executes multi-generational evolutionary loops (selection, crossover, mutation),
 * and converges to an optimal feasible timetable solution.
 */
@Component
public class GeneticAlgorithmEngine {

    private final GaFitnessEvaluator fitnessEvaluator;
    private final SelectionOperator selectionOperator;
    private final CrossoverOperator crossoverOperator;
    private final MutationOperator mutationOperator;
    private final Random random = new Random();

    public GeneticAlgorithmEngine(GaFitnessEvaluator fitnessEvaluator,
                                  SelectionOperator selectionOperator,
                                  CrossoverOperator crossoverOperator,
                                  MutationOperator mutationOperator) {
        this.fitnessEvaluator = fitnessEvaluator;
        this.selectionOperator = selectionOperator;
        this.crossoverOperator = crossoverOperator;
        this.mutationOperator = mutationOperator;
    }

    /**
     * Initializes a random population of candidate chromosomes based on context.
     */
    public List<Chromosome> initializePopulation(int populationSize, SchedulingContext context) {
        List<Chromosome> population = new ArrayList<>();

        for (int i = 0; i < populationSize; i++) {
            List<Gene> genes = new ArrayList<>();
            for (SchedulingContext.SubjectRequirement req : context.getSubjectRequirements()) {
                // Lectures
                for (int l = 0; l < req.getRequiredLectureSessions(); l++) {
                    genes.add(createRandomGene(req, false, context));
                }
                // Labs
                for (int lb = 0; lb < req.getRequiredLabSessions(); lb++) {
                    genes.add(createRandomGene(req, true, context));
                }
            }

            Chromosome chromosome = Chromosome.builder()
                    .chromosomeId(UUID.randomUUID().toString())
                    .genes(genes)
                    .build();

            fitnessEvaluator.evaluate(chromosome, context);
            population.add(chromosome);
        }

        return population;
    }

    /**
     * Evolves a population through one generation step.
     */
    public List<Chromosome> evolveGeneration(List<Chromosome> population,
                                             double crossoverRate,
                                             double mutationRate,
                                             int eliteCount,
                                             SchedulingContext context) {
        population.sort((c1, c2) -> Double.compare(c2.getFitness(), c1.getFitness()));
        List<Chromosome> newPopulation = new ArrayList<>();

        // Elitism: Preserve top N chromosomes directly
        for (int i = 0; i < Math.min(eliteCount, population.size()); i++) {
            newPopulation.add(population.get(i).deepCopy());
        }

        // Selection & Reproduction
        while (newPopulation.size() < population.size()) {
            List<Chromosome> parents = selectionOperator.select(population, 2);
            Chromosome child = crossoverOperator.crossover(parents.get(0), parents.get(1), crossoverRate);
            mutationOperator.mutate(child, mutationRate, context);
            fitnessEvaluator.evaluate(child, context);
            newPopulation.add(child);
        }

        return newPopulation;
    }

    private Gene createRandomGene(SchedulingContext.SubjectRequirement req, boolean isLab, SchedulingContext context) {
        List<DayOfWeek> days = context.getWorkingDays();
        DayOfWeek day = days.get(random.nextInt(days.size()));

        var slots = context.getTimeSlotsPerDay().get(day);
        String slotId = slots.get(random.nextInt(slots.size())).getId();

        List<String> faculties = context.getSubjectFacultyMapping().get(req.getSubjectId());
        String facultyId = (faculties != null && !faculties.isEmpty()) ? faculties.get(random.nextInt(faculties.size())) : req.getDefaultFacultyId();

        String roomId;
        if (isLab && context.getAvailableLabIds() != null && !context.getAvailableLabIds().isEmpty()) {
            roomId = context.getAvailableLabIds().get(random.nextInt(context.getAvailableLabIds().size()));
        } else if (context.getAvailableRoomIds() != null && !context.getAvailableRoomIds().isEmpty()) {
            roomId = context.getAvailableRoomIds().get(random.nextInt(context.getAvailableRoomIds().size()));
        } else {
            roomId = "ROOM-DEFAULT";
        }

        return Gene.builder()
                .geneId(UUID.randomUUID().toString())
                .subjectId(req.getSubjectId())
                .facultyId(facultyId)
                .roomId(roomId)
                .sectionId(context.getSectionId())
                .dayOfWeek(day)
                .timeSlotId(slotId)
                .isLabSession(isLab)
                .build();
    }
}
