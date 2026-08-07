package com.smartclassroom.scheduler.modules.timetable.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ga_generations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GaGenerationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "job_id", nullable = false)
    private String jobId;

    @Column(name = "generation_number", nullable = false)
    private Integer generationNumber;

    @Column(name = "best_fitness", nullable = false)
    private Double bestFitness;

    @Column(name = "avg_fitness", nullable = false)
    private Double avgFitness;

    @Column(name = "worst_fitness", nullable = false)
    private Double worstFitness;

    @Column(name = "hard_violations", nullable = false)
    @Builder.Default
    private Integer hardViolations = 0;

    @Column(name = "soft_penalty", nullable = false)
    @Builder.Default
    private Integer softPenalty = 0;

    @Column(name = "feasible_count", nullable = false)
    @Builder.Default
    private Integer feasibleCount = 0;

    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
