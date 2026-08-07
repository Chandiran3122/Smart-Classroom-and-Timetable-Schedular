package com.smartclassroom.scheduler.modules.timetable.ga.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.timetable.entity.*;
import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.config.PenaltyConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.config.RewardConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.*;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.InitializationType;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.TerminationStrategyType;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.FitnessEvaluationService;
import com.smartclassroom.scheduler.modules.timetable.ga.event.OptimizationCompletedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.event.OptimizationStartedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.repository.GaScheduleJobRepository;
import com.smartclassroom.scheduler.modules.timetable.ga.service.*;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class OptimizationServiceImpl implements OptimizationService {

    private final GaScheduleJobRepository jobRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final PopulationService populationService;
    private final EvolutionService evolutionService;
    private final FitnessEvaluationService fitnessEvaluationService;
    private final BestSolutionManager bestSolutionManager;
    private final TimetableGenerationService timetableGenerationService;
    private final ApplicationEventPublisher eventPublisher;

    private final Map<String, Boolean> cancellationMap = new ConcurrentHashMap<>();
    private final Map<String, OptimizationResultResponse> resultCache = new ConcurrentHashMap<>();

    public OptimizationServiceImpl(GaScheduleJobRepository jobRepository,
                                  TimeSlotRepository timeSlotRepository,
                                  PopulationService populationService,
                                  EvolutionService evolutionService,
                                  FitnessEvaluationService fitnessEvaluationService,
                                  BestSolutionManager bestSolutionManager,
                                  TimetableGenerationService timetableGenerationService,
                                  ApplicationEventPublisher eventPublisher) {
        this.jobRepository = jobRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.populationService = populationService;
        this.evolutionService = evolutionService;
        this.fitnessEvaluationService = fitnessEvaluationService;
        this.bestSolutionManager = bestSolutionManager;
        this.timetableGenerationService = timetableGenerationService;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public OptimizationProgressResponse startOptimization(String tenantId, String userId, OptimizationRequest request) {
        EvolutionConfig config = request.getEvolutionConfig() != null ? request.getEvolutionConfig() : EvolutionConfig.builder().build();

        GaScheduleJobEntity job = GaScheduleJobEntity.builder()
                .tenantId(tenantId)
                .timetableId(request.getTimetableId())
                .jobStatus(JobStatus.QUEUED)
                .populationSize(config.getPopulationSize())
                .maxGenerations(500)
                .crossoverRate(config.getCrossoverRate())
                .mutationRate(config.getMutationRate())
                .eliteCount(config.getEffectiveEliteCount())
                .createdBy(userId)
                .updatedBy(userId)
                .build();

        GaScheduleJobEntity savedJob = jobRepository.save(job);
        eventPublisher.publishEvent(new OptimizationStartedEvent(this, savedJob.getId(), request.getTimetableId(), request));

        runOptimizationAsync(savedJob.getId(), tenantId, request);

        return OptimizationProgressResponse.builder()
                .jobId(savedJob.getId())
                .timetableId(request.getTimetableId())
                .status(JobStatus.QUEUED)
                .currentGeneration(0)
                .maxGenerations(500)
                .build();
    }

    @Async
    public void runOptimizationAsync(String jobId, String tenantId, OptimizationRequest request) {
        GaScheduleJobEntity job = jobRepository.findById(jobId).orElse(null);
        if (job == null) return;

        long startTime = System.currentTimeMillis();
        cancellationMap.put(jobId, false);

        try {
            job.setJobStatus(JobStatus.RUNNING);
            job.setStartedAt(LocalDateTime.now());
            jobRepository.save(job);

            EvolutionConfig config = request.getEvolutionConfig() != null ? request.getEvolutionConfig() : EvolutionConfig.builder().build();
            PenaltyConfig penaltyConfig = request.getPenaltyConfig() != null ? request.getPenaltyConfig() : PenaltyConfig.builder().build();
            RewardConfig rewardConfig = request.getRewardConfig() != null ? request.getRewardConfig() : RewardConfig.builder().build();

            SchedulingContext context = buildSchedulingContext(tenantId, job.getTimetableId());

            // 1. Initialize Population
            List<Chromosome> population = populationService.initializePopulation(config.getPopulationSize(), config.getInitializationType(), context, config);
            fitnessEvaluationService.evaluatePopulationParallel(population, context, penaltyConfig, rewardConfig);

            Chromosome bestSoFar = population.stream().max(Comparator.comparingDouble(Chromosome::getFitness)).orElse(population.get(0));
            bestSolutionManager.updateBestSolution(jobId, 0, bestSoFar);

            List<Double> fitnessTrend = new ArrayList<>();
            fitnessTrend.add(bestSoFar.getFitness());

            TerminationStrategyType terminationReason = TerminationStrategyType.MAX_GENERATIONS;
            int maxGen = job.getMaxGenerations();
            int idleGenCount = 0;
            double lastBestFitness = bestSoFar.getFitness();

            // 2. Optimization Loop
            for (int gen = 1; gen <= maxGen; gen++) {
                if (Boolean.TRUE.equals(cancellationMap.get(jobId))) {
                    terminationReason = TerminationStrategyType.MANUAL_STOP;
                    job.setJobStatus(JobStatus.CANCELLED);
                    break;
                }

                GenerationResponse genResponse = evolutionService.evolveNextGeneration(gen, population, config, context);
                population = genResponse.getPopulation();

                Chromosome currentBest = genResponse.getBestChromosome();
                fitnessTrend.add(currentBest.getFitness());

                if (currentBest.getFitness() > lastBestFitness) {
                    bestSoFar = currentBest.deepCopy();
                    bestSolutionManager.updateBestSolution(jobId, gen, bestSoFar);
                    lastBestFitness = currentBest.getFitness();
                    idleGenCount = 0;
                } else {
                    idleGenCount++;
                }

                job.setCurrentGeneration(gen);
                job.setBestFitness(bestSoFar.getFitness());
                job.setHardViolations(bestSoFar.getHardViolations());
                job.setSoftPenalty(bestSoFar.getSoftPenalty());

                if (gen % 10 == 0) jobRepository.save(job);

                // Section 8: Termination Strategies
                if (bestSoFar.isFeasible() && bestSoFar.getFitness() >= request.getTargetFitness()) {
                    terminationReason = TerminationStrategyType.TARGET_FITNESS;
                    job.setIsConverged(true);
                    break;
                }

                if (idleGenCount >= request.getMaxIdleGenerations()) {
                    terminationReason = TerminationStrategyType.NO_IMPROVEMENT;
                    break;
                }

                long elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000;
                if (elapsedSeconds >= request.getTimeLimitSeconds()) {
                    terminationReason = TerminationStrategyType.TIME_LIMIT;
                    break;
                }
            }

            if (job.getJobStatus() != JobStatus.CANCELLED) {
                job.setJobStatus(JobStatus.COMPLETED);
            }
            job.setCompletedAt(LocalDateTime.now());
            jobRepository.save(job);

            // Construct Result Response
            FitnessReportResponse fitReport = FitnessReportResponse.builder()
                    .chromosomeId(bestSoFar.getChromosomeId())
                    .overallFitnessScore(bestSoFar.getFitness())
                    .hardPenaltyScore(bestSoFar.getHardViolations() * 10000)
                    .softPenaltyScore(bestSoFar.getSoftPenalty())
                    .isFeasible(bestSoFar.isFeasible())
                    .build();

            ConstraintReportResponse constReport = ConstraintReportResponse.builder()
                    .hardViolationCount(bestSoFar.getHardViolations())
                    .softPenaltyTotal(bestSoFar.getSoftPenalty())
                    .constraintSatisfactionPercentage(bestSoFar.isFeasible() ? 100.0 : Math.max(0, 100.0 - bestSoFar.getHardViolations() * 10.0))
                    .build();

            OptimizationResultResponse resultResponse = OptimizationResultResponse.builder()
                    .jobId(jobId)
                    .timetableId(job.getTimetableId())
                    .isFeasible(bestSoFar.isFeasible())
                    .finalBestFitness(bestSoFar.getFitness())
                    .totalGenerationsExecuted(job.getCurrentGeneration())
                    .terminationReason(terminationReason)
                    .totalDurationMs(System.currentTimeMillis() - startTime)
                    .fitnessReport(fitReport)
                    .constraintReport(constReport)
                    .generationFitnessTrend(fitnessTrend)
                    .build();

            resultCache.put(jobId, resultResponse);
            eventPublisher.publishEvent(new OptimizationCompletedEvent(this, jobId, resultResponse));

        } catch (Exception e) {
            job.setJobStatus(JobStatus.FAILED);
            job.setErrorMessage(e.getMessage());
            job.setCompletedAt(LocalDateTime.now());
            jobRepository.save(job);
        } finally {
            cancellationMap.remove(jobId);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public OptimizationProgressResponse getOptimizationProgress(String jobId) {
        GaScheduleJobEntity job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found: " + jobId));

        return OptimizationProgressResponse.builder()
                .jobId(job.getId())
                .timetableId(job.getTimetableId())
                .status(job.getJobStatus())
                .currentGeneration(job.getCurrentGeneration())
                .maxGenerations(job.getMaxGenerations())
                .bestFitness(job.getBestFitness() != null ? job.getBestFitness() : 0.0)
                .minHardViolations(job.getHardViolations() != null ? job.getHardViolations() : 0)
                .build();
    }

    @Override
    public OptimizationResultResponse getOptimizationResult(String jobId) {
        return resultCache.get(jobId);
    }

    @Override
    public void cancelOptimization(String jobId) {
        cancellationMap.put(jobId, true);
    }

    @Override
    @Transactional
    public TimetableGenerationResponse generateBestTimetable(String jobId, String userId) {
        GaScheduleJobEntity job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found: " + jobId));

        Chromosome best = bestSolutionManager.getBestSolution(jobId);
        if (best == null) {
            throw new ResourceNotFoundException("No best solution found for job: " + jobId);
        }

        SchedulingContext context = buildSchedulingContext(job.getTenantId(), job.getTimetableId());
        return timetableGenerationService.generateAndPublishTimetable(job.getTimetableId(), best, context, userId);
    }

    private SchedulingContext buildSchedulingContext(String tenantId, String timetableId) {
        List<TimeSlotEntity> timeSlots = timeSlotRepository.findByTenantId(tenantId);
        Map<DayOfWeek, List<TimeSlotEntity>> slotsPerDay = timeSlots.stream()
                .collect(Collectors.groupingBy(TimeSlotEntity::getWorkingDay));

        List<DayOfWeek> days = new ArrayList<>(slotsPerDay.keySet());
        if (days.isEmpty()) {
            days = List.of(DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY);
        }

        List<SchedulingContext.SubjectRequirement> reqs = List.of(
                SchedulingContext.SubjectRequirement.builder().subjectId("SUB-CS101").subjectCode("CS101").requiredLectureSessions(3).requiredLabSessions(1).isLabRequired(true).defaultFacultyId("FAC-01").build(),
                SchedulingContext.SubjectRequirement.builder().subjectId("SUB-MA101").subjectCode("MA101").requiredLectureSessions(4).requiredLabSessions(0).isLabRequired(false).defaultFacultyId("FAC-02").build()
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
}
