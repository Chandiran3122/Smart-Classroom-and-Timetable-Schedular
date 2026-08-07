package com.smartclassroom.scheduler.modules.timetable.ga.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * A chromosome represents a complete candidate timetable solution.
 * It contains a list of Gene assignments and tracks its fitness and violations.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Chromosome {

    @Builder.Default
    private String chromosomeId = UUID.randomUUID().toString();

    @Builder.Default
    private List<Gene> genes = new ArrayList<>();

    /** Fitness score [0.0, 1.0] — higher = better */
    @Builder.Default
    private double fitness = 0.0;

    /** Number of hard constraint violations */
    @Builder.Default
    private int hardViolations = 0;

    /** Total weighted soft penalty */
    @Builder.Default
    private int softPenalty = 0;

    /** Whether all hard constraints are satisfied */
    @Builder.Default
    private boolean feasible = false;

    /**
     * Creates a deep copy of this chromosome with a new unique ID.
     * Used during crossover to avoid aliasing.
     */
    public Chromosome deepCopy() {
        List<Gene> copiedGenes = new ArrayList<>();
        for (Gene g : this.genes) {
            copiedGenes.add(Gene.builder()
                    .geneId(UUID.randomUUID().toString())
                    .subjectId(g.getSubjectId())
                    .facultyId(g.getFacultyId())
                    .roomId(g.getRoomId())
                    .sectionId(g.getSectionId())
                    .batchId(g.getBatchId())
                    .dayOfWeek(g.getDayOfWeek())
                    .timeSlotId(g.getTimeSlotId())
                    .isLabSession(g.isLabSession())
                    .build());
        }
        return Chromosome.builder()
                .chromosomeId(UUID.randomUUID().toString())
                .genes(copiedGenes)
                .fitness(this.fitness)
                .hardViolations(this.hardViolations)
                .softPenalty(this.softPenalty)
                .feasible(this.feasible)
                .build();
    }

    /** Computed: total gene count */
    public int size() {
        return genes.size();
    }
}
