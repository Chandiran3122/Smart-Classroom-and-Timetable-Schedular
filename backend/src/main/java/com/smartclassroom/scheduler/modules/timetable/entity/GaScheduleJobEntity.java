package com.smartclassroom.scheduler.modules.timetable.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "ga_schedule_jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class GaScheduleJobEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "timetable_id", nullable = false)
    private String timetableId;

    @Enumerated(EnumType.STRING)
    @Column(name = "job_status", nullable = false)
    @Builder.Default
    private JobStatus jobStatus = JobStatus.QUEUED;

    @Column(name = "population_size", nullable = false)
    @Builder.Default
    private Integer populationSize = 100;

    @Column(name = "max_generations", nullable = false)
    @Builder.Default
    private Integer maxGenerations = 500;

    @Column(name = "crossover_rate", nullable = false)
    @Builder.Default
    private Double crossoverRate = 0.80;

    @Column(name = "mutation_rate", nullable = false)
    @Builder.Default
    private Double mutationRate = 0.10;

    @Column(name = "elite_count", nullable = false)
    @Builder.Default
    private Integer eliteCount = 5;

    @Column(name = "current_generation", nullable = false)
    @Builder.Default
    private Integer currentGeneration = 0;

    @Column(name = "best_fitness")
    private Double bestFitness;

    @Column(name = "hard_violations")
    private Integer hardViolations;

    @Column(name = "soft_penalty")
    private Integer softPenalty;

    @Column(name = "is_converged", nullable = false)
    @Builder.Default
    private Boolean isConverged = false;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "error_message", columnDefinition = "TEXT")
    private String errorMessage;
}
