package com.smartclassroom.scheduler.modules.timetable.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ga_best_chromosomes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GaBestChromosomeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "job_id", nullable = false)
    private String jobId;

    @Column(name = "timetable_id", nullable = false)
    private String timetableId;

    @Column(name = "generation_found", nullable = false)
    private Integer generationFound;

    @Column(name = "fitness", nullable = false)
    private Double fitness;

    @Column(name = "hard_violations", nullable = false)
    @Builder.Default
    private Integer hardViolations = 0;

    @Column(name = "soft_penalty", nullable = false)
    @Builder.Default
    private Integer softPenalty = 0;

    @Column(name = "is_feasible", nullable = false)
    @Builder.Default
    private Boolean isFeasible = false;

    @Column(name = "is_selected", nullable = false)
    @Builder.Default
    private Boolean isSelected = false;

    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
