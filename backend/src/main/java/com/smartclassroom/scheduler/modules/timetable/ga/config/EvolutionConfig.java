package com.smartclassroom.scheduler.modules.timetable.ga.config;

import com.smartclassroom.scheduler.modules.timetable.ga.enums.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EvolutionConfig {

    @Builder.Default
    private int populationSize = 100;

    @Builder.Default
    private double elitePercentage = 0.05; // 5%

    @Builder.Default
    private int fixedEliteCount = 5;

    @Builder.Default
    private boolean useDynamicElitism = false;

    @Builder.Default
    private double crossoverRate = 0.80; // 80%

    @Builder.Default
    private double mutationRate = 0.10; // 10%

    @Builder.Default
    private double repairRate = 1.0; // 100% repair applied to unfeasible offspring

    @Builder.Default
    private InitializationType initializationType = InitializationType.CONSTRAINT_AWARE;

    @Builder.Default
    private SelectionType selectionType = SelectionType.TOURNAMENT;

    @Builder.Default
    private CrossoverType crossoverType = CrossoverType.UNIFORM;

    @Builder.Default
    private MutationType mutationType = MutationType.ADAPTIVE;

    @Builder.Default
    private RepairType repairType = RepairType.ALL_CONFLICTS;

    // Tournament configuration
    @Builder.Default
    private int tournamentSize = 5;

    @Builder.Default
    private boolean tournamentReplacement = true;

    @Builder.Default
    private double tournamentWinnerProbability = 0.85;

    // Randomization settings
    @Builder.Default
    private boolean useDeterministicMode = false;

    private Long randomSeed;

    @Builder.Default
    private boolean useSecureRandom = false;

    public int getEffectiveEliteCount() {
        if (useDynamicElitism) {
            return Math.max(1, (int) Math.round(populationSize * elitePercentage));
        }
        return Math.max(1, fixedEliteCount);
    }
}
