# Phase 14.3 Preparation Blueprint: Fitness Evaluation & Full Optimization Loop

## 1. Scope & Objective
Phase 14.3 will complete the AI Scheduling Engine by implementing the **Fitness Evaluation & Multi-threaded Optimization Loop** using the Phase 14.2 Evolutionary Pipeline (`EvolutionService`).

---

## 2. Planned Architecture

```
                                Evolutionary Pipeline (Phase 14.2)
                                                 │
                                                 ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                      Phase 14.3 Optimization Controller                        │
├──────────────────────────────┬──────────────────────────────────────────────────┤
│ Parallel Fitness Evaluator   │ Multi-threaded Chromosome Scoring                │
│ Soft Penalty Aggregator      │ Workload, Shift, Idle Hours, Equipment Rewards   │
│ Optimization Loop Runner     │ Max Generations, Stagnation, Target Fitness      │
│ Termination Criteria         │ Convergence Delta, Max Idle Generations          │
│ Timetable Publisher          │ Gene -> TimetableEntry Entity Persistence        │
└──────────────────────────────┴──────────────────────────────────────────────────┘
```

---

## 3. Planned Key Components

### 3.1 Parallel Fitness Evaluator (`ParallelFitnessEvaluator`)
- Evaluates chromosome populations concurrently using Java `ForkJoinPool` or parallel streams.
- Aggregates hard constraint violation counts & weighted soft constraint penalties.

### 3.2 Constraint Weight Matrix (`SoftConstraintScorer`)
- `SC-001` (Shift Preference): Penalty 10
- `SC-002` (Balanced Workload): Penalty 15
- `SC-003` (Idle Hours): Penalty 5
- `SC-004` (Preferred Room): Penalty 5
- `SC-005` (Preferred Lab): Penalty 5
- `SC-006` (Lecture Sequence): Penalty 8

### 3.3 Termination Criteria (`ConvergenceMonitor`)
- **Feasibility Reached**: Hard Violations $= 0$.
- **Fitness Threshold**: Fitness score $\ge 0.99$.
- **Stagnation Stop**: No fitness improvement over 50 consecutive generations.
- **Max Generation Stop**: Reached `maxGenerations` limit.

### 3.4 Timetable Entry Publisher (`TimetablePublisherService`)
- Converts top-ranked chromosome genes into `TimetableEntryEntity` database rows.
- Updates `TimetableEntity` status to `VALIDATED` or `PUBLISHED`.
