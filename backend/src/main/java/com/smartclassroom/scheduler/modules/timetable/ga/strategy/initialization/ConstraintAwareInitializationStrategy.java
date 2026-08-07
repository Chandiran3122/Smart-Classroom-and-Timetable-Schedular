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
import java.util.*;

@Component
public class ConstraintAwareInitializationStrategy implements PopulationInitializationStrategy {

    private final RandomProvider randomProvider;
    private final GaFitnessEvaluator fitnessEvaluator;

    public ConstraintAwareInitializationStrategy(RandomProvider randomProvider, GaFitnessEvaluator fitnessEvaluator) {
        this.randomProvider = randomProvider;
        this.fitnessEvaluator = fitnessEvaluator;
    }

    @Override
    public InitializationType getType() {
        return InitializationType.CONSTRAINT_AWARE;
    }

    @Override
    public List<Chromosome> initialize(int populationSize, SchedulingContext context, EvolutionConfig config) {
        List<Chromosome> population = new ArrayList<>();

        for (int i = 0; i < populationSize; i++) {
            List<Gene> genes = new ArrayList<>();
            Set<String> usedFacultySlots = new HashSet<>();
            Set<String> usedRoomSlots = new HashSet<>();
            Set<String> usedSectionSlots = new HashSet<>();

            for (SchedulingContext.SubjectRequirement req : context.getSubjectRequirements()) {
                // Add lectures
                for (int l = 0; l < req.getRequiredLectureSessions(); l++) {
                    genes.add(createConflictAwareGene(req, false, context, config, usedFacultySlots, usedRoomSlots, usedSectionSlots));
                }
                // Add labs
                for (int lb = 0; lb < req.getRequiredLabSessions(); lb++) {
                    genes.add(createConflictAwareGene(req, true, context, config, usedFacultySlots, usedRoomSlots, usedSectionSlots));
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

    private Gene createConflictAwareGene(SchedulingContext.SubjectRequirement req, boolean isLab,
                                        SchedulingContext context, EvolutionConfig config,
                                        Set<String> usedFacultySlots, Set<String> usedRoomSlots, Set<String> usedSectionSlots) {

        List<DayOfWeek> days = new ArrayList<>(context.getWorkingDays());
        Collections.shuffle(days, randomProvider.getRandom(config));

        List<String> faculties = context.getSubjectFacultyMapping().get(req.getSubjectId());
        String facultyId = (faculties != null && !faculties.isEmpty())
                ? faculties.get(randomProvider.nextInt(faculties.size(), config))
                : req.getDefaultFacultyId();

        List<String> roomPool = isLab ? context.getAvailableLabIds() : context.getAvailableRoomIds();
        if (roomPool == null || roomPool.isEmpty()) roomPool = List.of("ROOM-DEFAULT");

        for (DayOfWeek day : days) {
            List<TimeSlotEntity> slots = context.getTimeSlotsPerDay().get(day);
            if (slots == null || slots.isEmpty()) continue;
            for (TimeSlotEntity slot : slots) {
                String secKey = context.getSectionId() + "|" + day + "|" + slot.getId();
                String facKey = facultyId + "|" + day + "|" + slot.getId();

                if (!usedSectionSlots.contains(secKey) && !usedFacultySlots.contains(facKey)) {
                    for (String room : roomPool) {
                        String roomKey = room + "|" + day + "|" + slot.getId();
                        if (!usedRoomSlots.contains(roomKey)) {
                            usedSectionSlots.add(secKey);
                            usedFacultySlots.add(facKey);
                            usedRoomSlots.add(roomKey);

                            return Gene.builder()
                                    .geneId(UUID.randomUUID().toString())
                                    .subjectId(req.getSubjectId())
                                    .facultyId(facultyId)
                                    .roomId(room)
                                    .sectionId(context.getSectionId())
                                    .dayOfWeek(day)
                                    .timeSlotId(slot.getId())
                                    .isLabSession(isLab)
                                    .build();
                        }
                    }
                }
            }
        }

        // Fallback random assignment if no non-conflicting slot is found
        DayOfWeek fallbackDay = days.get(0);
        List<TimeSlotEntity> slots = context.getTimeSlotsPerDay().get(fallbackDay);
        String fallbackSlot = slots.get(0).getId();
        String fallbackRoom = roomPool.get(0);

        return Gene.builder()
                .geneId(UUID.randomUUID().toString())
                .subjectId(req.getSubjectId())
                .facultyId(facultyId)
                .roomId(fallbackRoom)
                .sectionId(context.getSectionId())
                .dayOfWeek(fallbackDay)
                .timeSlotId(fallbackSlot)
                .isLabSession(isLab)
                .build();
    }
}
