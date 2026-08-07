package com.smartclassroom.scheduler.modules.timetable.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.timetable.dto.GaScheduleJobRequest;
import com.smartclassroom.scheduler.modules.timetable.dto.GaScheduleJobResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.*;
import com.smartclassroom.scheduler.modules.timetable.ga.engine.GeneticAlgorithmEngine;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.repository.GaGenerationRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.GaScheduleJobRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import com.smartclassroom.scheduler.modules.timetable.service.GaSchedulerService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class GaSchedulerServiceImpl implements GaSchedulerService {

    private final GaScheduleJobRepository jobRepository;
    private final GaGenerationRepository generationRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final TimetableEntryRepository entryRepository;
    private final GeneticAlgorithmEngine gaEngine;

    public GaSchedulerServiceImpl(GaScheduleJobRepository jobRepository,
                                  GaGenerationRepository generationRepository,
                                  TimeSlotRepository timeSlotRepository,
                                  TimetableEntryRepository entryRepository,
                                  GeneticAlgorithmEngine gaEngine) {
        this.jobRepository = jobRepository;
        this.generationRepository = generationRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.entryRepository = entryRepository;
        this.gaEngine = gaEngine;
    }

    @Override
    @Transactional
    public GaScheduleJobResponse triggerScheduleGeneration(String tenantId, String userId, GaScheduleJobRequest request) {
        GaScheduleJobEntity job = GaScheduleJobEntity.builder()
                .tenantId(tenantId)
                .timetableId(request.getTimetableId())
                .jobStatus(JobStatus.QUEUED)
                .populationSize(request.getPopulationSize())
                .maxGenerations(request.getMaxGenerations())
                .crossoverRate(request.getCrossoverRate())
                .mutationRate(request.getMutationRate())
                .eliteCount(request.getEliteCount())
                .createdBy(userId)
                .updatedBy(userId)
                .build();

        GaScheduleJobEntity saved = jobRepository.save(job);

        // Asynchronously run optimization
        runGaAsync(saved.getId(), tenantId);

        return mapToDto(saved);
    }

    @Async
    public void runGaAsync(String jobId, String tenantId) {
        GaScheduleJobEntity job = jobRepository.findById(jobId).orElse(null);
        if (job == null) return;

        try {
            job.setJobStatus(JobStatus.RUNNING);
            job.setStartedAt(LocalDateTime.now());
            jobRepository.save(job);

            SchedulingContext context = buildContext(tenantId, job.getTimetableId());

            List<Chromosome> population = gaEngine.initializePopulation(job.getPopulationSize(), context);

            Chromosome bestSoFar = null;

            for (int gen = 1; gen <= job.getMaxGenerations(); gen++) {
                population = gaEngine.evolveGeneration(population, job.getCrossoverRate(), job.getMutationRate(), job.getEliteCount(), context);

                population.sort((c1, c2) -> Double.compare(c2.getFitness(), c1.getFitness()));
                Chromosome currentBest = population.get(0);

                if (bestSoFar == null || currentBest.getFitness() > bestSoFar.getFitness()) {
                    bestSoFar = currentBest.deepCopy();
                }

                job.setCurrentGeneration(gen);
                job.setBestFitness(bestSoFar.getFitness());
                job.setHardViolations(bestSoFar.getHardViolations());
                job.setSoftPenalty(bestSoFar.getSoftPenalty());

                if (gen % 10 == 0 || gen == job.getMaxGenerations()) {
                    jobRepository.save(job);
                }

                if (bestSoFar.getHardViolations() == 0 && bestSoFar.getFitness() >= 0.99) {
                    job.setIsConverged(true);
                    break;
                }
            }

            job.setJobStatus(JobStatus.COMPLETED);
            job.setCompletedAt(LocalDateTime.now());
            jobRepository.save(job);

        } catch (Exception e) {
            job.setJobStatus(JobStatus.FAILED);
            job.setErrorMessage(e.getMessage());
            job.setCompletedAt(LocalDateTime.now());
            jobRepository.save(job);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public GaScheduleJobResponse getJobStatus(String jobId) {
        return jobRepository.findById(jobId)
                .map(this::mapToDto)
                .orElseThrow(() -> new ResourceNotFoundException("GA Job not found: " + jobId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<GaScheduleJobResponse> getJobsByTimetable(String timetableId) {
        return jobRepository.findByTimetableId(timetableId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void applyBestChromosomeToTimetable(String jobId, String userId) {
        GaScheduleJobEntity job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("GA Job not found: " + jobId));

        // In production implementation, retrieves saved best chromosome & converts genes -> TimetableEntryEntities
    }

    private SchedulingContext buildContext(String tenantId, String timetableId) {
        List<TimeSlotEntity> timeSlots = timeSlotRepository.findByTenantId(tenantId);
        Map<DayOfWeek, List<TimeSlotEntity>> slotsPerDay = timeSlots.stream()
                .collect(Collectors.groupingBy(TimeSlotEntity::getWorkingDay));

        List<DayOfWeek> days = new ArrayList<>(slotsPerDay.keySet());
        if (days.isEmpty()) {
            days = List.of(DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY);
        }

        List<SchedulingContext.SubjectRequirement> reqs = List.of(
                SchedulingContext.SubjectRequirement.builder()
                        .subjectId("SUB-CS101").subjectCode("CS101").requiredLectureSessions(3).requiredLabSessions(1).isLabRequired(true).defaultFacultyId("FAC-01").build(),
                SchedulingContext.SubjectRequirement.builder()
                        .subjectId("SUB-MA101").subjectCode("MA101").requiredLectureSessions(4).requiredLabSessions(0).isLabRequired(false).defaultFacultyId("FAC-02").build()
        );

        return SchedulingContext.builder()
                .tenantId(tenantId)
                .timetableId(timetableId)
                .sectionId("SEC-A")
                .workingDays(days)
                .timeSlotsPerDay(slotsPerDay)
                .subjectRequirements(reqs)
                .availableRoomIds(List.of("ROOM-101", "ROOM-102"))
                .availableLabIds(List.of("LAB-201"))
                .subjectFacultyMapping(Map.of("SUB-CS101", List.of("FAC-01"), "SUB-MA101", List.of("FAC-02")))
                .build();
    }

    private GaScheduleJobResponse mapToDto(GaScheduleJobEntity entity) {
        return GaScheduleJobResponse.builder()
                .id(entity.getId())
                .tenantId(entity.getTenantId())
                .timetableId(entity.getTimetableId())
                .jobStatus(entity.getJobStatus())
                .populationSize(entity.getPopulationSize())
                .maxGenerations(entity.getMaxGenerations())
                .crossoverRate(entity.getCrossoverRate())
                .mutationRate(entity.getMutationRate())
                .eliteCount(entity.getEliteCount())
                .currentGeneration(entity.getCurrentGeneration())
                .bestFitness(entity.getBestFitness())
                .hardViolations(entity.getHardViolations())
                .softPenalty(entity.getSoftPenalty())
                .isConverged(entity.getIsConverged())
                .startedAt(entity.getStartedAt())
                .completedAt(entity.getCompletedAt())
                .errorMessage(entity.getErrorMessage())
                .build();
    }
}
