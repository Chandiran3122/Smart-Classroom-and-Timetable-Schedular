# Phase 14.2: Genetic Algorithm Engine — Evolutionary Operations Architecture

## 1. Pipeline Flow Diagram

```mermaid
graph TD
    A[Current Population] --> B[Sort Descending by Fitness]
    B --> C[Extract Elites]
    B --> D[Parent Selection Strategy]
    D --> E[Crossover Strategy]
    E --> F[Mutation Strategy]
    F --> G[Constraint Repair Strategy]
    C --> H[Population Merge & Resize]
    G --> H
    H --> I[Publish GenerationCompletedEvent]
    I --> J[New Generation Population & Statistics]
```

---

## 2. Selection Strategies (Section 2 & 3)

| Strategy | Description | Configuration |
|---|---|---|
| `TournamentSelectionStrategy` | Picks $k$ random chromosomes, returns best with probability $p$. | `tournamentSize`, `tournamentReplacement`, `tournamentWinnerProbability` |
| `RouletteWheelSelectionStrategy` | Probability proportional to fitness. | `randomProvider` |
| `RankSelectionStrategy` | Selection probability based on ascending rank ordering. | None |
| `RandomSelectionStrategy` | Uniform random selection from pool. | None |
| `EliteSelectionStrategy` | Selects strictly from top fittest chromosomes. | None |
| `StochasticUniversalSamplingStrategy` | Equidistant pointer sampling across fitness wheel. | `selectCount` |

---

## 3. Crossover Strategies (Section 4)

| Strategy | Description |
|---|---|
| `SinglePointCrossoverStrategy` | Swaps genes after a single random split point. |
| `TwoPointCrossoverStrategy` | Swaps segment of genes between two random split points. |
| `UniformCrossoverStrategyImpl` | Swaps each gene independently with 50% probability. |
| `MultiPointCrossoverStrategy` | Swaps gene blocks at periodic interval boundaries. |
| `OrderBasedCrossoverStrategy` | Preserves gene sequence order while swapping selected genes. |
| `CustomTimetableCrossoverStrategy` | Preserves contiguous laboratory blocks during crossover. |

---

## 4. Mutation Strategies (Section 5)

| Strategy | Description |
|---|---|
| `SwapMutationStrategy` | Swaps time slot & day of two genes within chromosome. |
| `RandomAssignmentMutationStrategy` | Reassigns gene to random day & slot. |
| `RoomMutationStrategy` | Reassigns gene to random compatible room/lab. |
| `FacultyMutationStrategy` | Reassigns gene to alternate qualified faculty. |
| `TimeSlotMutationStrategy` | Mutates time slot within same working day. |
| `DayMutationStrategy` | Mutates working day while retaining time slot. |
| `SectionMutationStrategy` | Scopes assignment to target section context. |
| `SubjectMutationStrategy` | Reassigns subject assignment. |
| `AdaptiveMutationStrategy` | Swaps if valid, random reassigns if unfeasible. |

---

## 5. Repair Strategies (Section 6)

`TimetableRepairStrategyImpl`:
1. Scans chromosome for faculty, room, or section collision keys.
2. For each conflicting gene, searches for an unallocated `(Day, TimeSlot, Room)` triplet.
3. Re-evaluates chromosome fitness and updates feasibility.

---

## 6. Randomization & Reproducibility (Section 10)

`RandomProvider` supports:
- Pseudo-random execution via `ThreadLocal<Random>`.
- Deterministic reproducible experiments via `EvolutionConfig.randomSeed`.
- High-entropy cryptographic random via `SecureRandom`.
