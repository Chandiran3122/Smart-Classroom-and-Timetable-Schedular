# Phase 14.1 – AI Genetic Algorithm Scheduler Architecture

## Overview
Phase 14.1 implements the asynchronous **Genetic Algorithm (GA) Optimization Solver Engine** for generating constraint-satisfying academic timetables.

---

## 1. Engine Architecture

```mermaid
graph TD
    A[Client API Request] -->|POST /api/v1/engine/ga/trigger| B[GaSchedulerController]
    B --> C[GaSchedulerServiceImpl]
    C -->|Save Job: QUEUED| D[(ga_schedule_jobs)]
    C -->|@Async Run| E[GeneticAlgorithmEngine]
    
    subgraph GA Optimization Loop
        E --> F[Initialize Population]
        F --> G[Evaluate Fitness]
        G --> H{Converged / Max Gen?}
        H -->|No| I[Tournament Selection]
        I --> J[Uniform Crossover]
        J --> K[Random Slot & Room Mutation]
        K --> G
        H -->|Yes| L[Extract Best Chromosome]
    end
    
    L --> M[Update Job Status: COMPLETED]
    M --> N[(ga_schedule_jobs)]
```

---

## 2. Fitness Evaluation Formula
$$\text{Fitness} = \frac{1.0}{1.0 + (\text{Hard Violations} \times 1000.0) + \text{Soft Penalty}}$$

- **Feasible Solution**: Hard Violations $= 0$
- **Convergence Criterion**: Hard Violations $= 0$ and Fitness $\ge 0.99$

---

## 3. Database Schema

- `ga_schedule_jobs`: Tracks optimization job parameters, status, best fitness, and hard/soft metrics.
- `ga_generations`: Records per-generation metrics (`best_fitness`, `avg_fitness`, `feasible_count`).
- `ga_best_chromosomes`: Persists candidate chromosome solutions.
- `scheduling_config`: Key-value store for tenant-specific GA parameters.

---

## 4. Test Verification
- **Total Suite Tests**: 86 tests passed (`Tests run: 86, Failures: 0, Errors: 0`).
- **GA Engine Tests**: `GeneticAlgorithmEngineTest.java` (Population initialization & generational evolution verified).
