package com.smartclassroom.scheduler.modules.timetable.ga.strategy.initialization;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.InitializationType;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.GaFitnessEvaluator;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class RandomInitializationStrategy implements PopulationInitializationStrategy {

    private final RandomProvider randomProvider;
    private final GaFitnessEvaluator fitnessEvaluator;

    public RandomInitializationStrategy(RandomProvider randomProvider, GaFitnessEvaluator fitnessEvaluator) {
        this.randomProvider = randomProvider;
        this.fitnessEvaluator = fitnessEvaluator;
    }

    @Override
    public InitializationType getType() {
        return InitializationType.RANDOM;
    }

    @Override
    public List<Chromosome> initialize(int populationSize, SchedulingContext context, EvolutionConfig config) {
        List<Chromosome> population = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            List<Gene> genes = new ArrayList<>();
            for (SchedulingContext.SubjectRequirement req : context.getSubjectRequirements()) {
                for (int l = 0; l < req.getRequiredLectureSessions(); l++) {
                    genes.add(createRandomGene(req, false, context, config));
                }
                for (int lb = 0; lb < req.getRequiredLabSessions(); lb++) {
                    genes.add(createRandomGene(req, true, context, config));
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

    private Gene createRandomGene(SchedulingContext.SubjectRequirement req, boolean isLab, SchedulingContext context, EvolutionConfig config) {
        List<DayOfWeek> days = context.getWorkingDays();
        DayOfWeek day = days.get(randomProvider.nextInt(days.size(), config));

        List<TimeSlotEntity> slots = context.getTimeSlotsPerDay().get(day);
        String slotId = slots.get(randomProvider.nextInt(slots.size(), config)).getId();

        List<String> faculties = context.getSubjectFacultyMapping().get(req.getSubjectId());
        String facultyId = (faculties != null && !faculties.isEmpty())
                ? faculties.get(randomProvider.nextInt(faculties.size(), config))
                : req.getDefaultFacultyId();

        String roomId;
        if (isLab && context.getAvailableLabIds() != null && !context.getAvailableLabIds().isEmpty()) {
            roomId = context.getAvailableLabIds().get(randomProvider.nextInt(context.getAvailableLabIds().size(), config));
        } else if (context.getAvailableRoomIds() != null && !context.getAvailableRoomIds().isEmpty()) {
            roomId = context.getAvailableRoomIds().get(randomProvider.nextInt(context.getAvailableRoomIds().size(), config));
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
