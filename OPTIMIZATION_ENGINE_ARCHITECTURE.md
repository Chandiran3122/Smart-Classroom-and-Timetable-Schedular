# Phase 14.3: Genetic Algorithm Fitness Engine & Optimization Loop Architecture

## 1. System Architecture

```mermaid
graph TD
    A[REST API Request] -->|POST /api/v1/engine/optimization/start| B[OptimizationController]
    B --> C[OptimizationServiceImpl]
    C -->|Save Job: QUEUED| D[(ga_schedule_jobs)]
    C -->|@Async Run| E[Parallel Fitness & Optimization Engine]
    
    subgraph Multi-Threaded Optimization Loop
        E --> F[Initialize Population]
        F --> G[Parallel Fitness Evaluation]
        G --> H[Check Termination Strategies]
        H -->|Not Terminated| I[Evolve Population - Phase 14.2 Pipeline]
        I --> G
        H -->|Terminated| J[Best Solution Cache & Telemetry Report]
    end
    
    J --> K[Generate & Publish Active Database Timetable]
    K --> L[(timetables & timetable_entries)]
```

---

## 2. Configurable Fitness & Penalty Model

$$\text{Net Penalty} = \max(0, \text{HardPenalty} + \text{SoftPenalty} - \text{RewardScore})$$

$$\text{Fitness Score} = \frac{1.0}{1.0 + \text{Net Penalty}}$$

### Configurable Penalty Weights (`PenaltyConfig`)
- `facultySimultaneousPenalty`: 10,000 pts
- `roomOverlapPenalty`: 10,000 pts
- `sectionSimultaneousPenalty`: 10,000 pts
- `labCapacityPenalty`: 5,000 pts
- `preferredRoomPenalty`: 5 pts

### Configurable Reward Weights (`RewardConfig`)
- `balancedScheduleReward`: 100 pts
- `facultySatisfactionReward`: 50 pts

---

## 3. Parallel Fitness Evaluation (`FitnessEvaluationServiceImpl`)
- Utilizes Java parallel streams (`population.parallelStream().forEach(...)`) for concurrent multi-threaded chromosome scoring.
- Computes hard violations, soft penalties, and rewards simultaneously across available CPU cores.

---

## 4. Termination Strategies (`TerminationStrategyType`)
1. `MAX_GENERATIONS`: Reached max generation ceiling.
2. `TARGET_FITNESS`: Solution fitness reached target (e.g. $\ge 0.99$).
3. `NO_IMPROVEMENT`: Stagnation limit reached (e.g. 50 generations without fitness gain).
4. `TIME_LIMIT`: Wall-clock execution time limit reached.
5. `MANUAL_STOP`: User requested job cancellation.

---

## 5. REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/engine/optimization/start` | Start parallel GA timetable optimization job |
| `GET` | `/api/v1/engine/optimization/jobs/{jobId}/progress` | Get real-time progress & generation telemetry |
| `GET` | `/api/v1/engine/optimization/jobs/{jobId}/result` | Get final optimization result report |
| `POST` | `/api/v1/engine/optimization/jobs/{jobId}/cancel` | Cancel in-flight optimization job |
| `POST` | `/api/v1/engine/optimization/jobs/{jobId}/generate-timetable` | Convert best chromosome into active timetable database entries |
