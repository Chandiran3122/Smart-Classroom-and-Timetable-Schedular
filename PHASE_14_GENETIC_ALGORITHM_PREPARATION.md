# Phase 14 Preparation Blueprint: AI Genetic Algorithm Scheduler

## 1. Objective
Phase 14 implements the **Genetic Algorithm (GA) Optimization Solver** that powers the AI Timetable Generator. It takes constraint definitions, scheduling input (subjects, faculty, sections, rooms, slots), and produces optimal or near-optimal timetable solutions by evolving a population of candidate chromosomes.

---

## 2. Planned Data Models

### 2.1 Population
- `populationSize: int` — e.g., 100–500 chromosomes per generation
- `maxGenerations: int` — stopping criteria (e.g., 1000 generations)
- `eliteCount: int` — number of elite chromosomes preserved without mutation

### 2.2 Chromosome (`ChromosomeModel` — implemented in Phase 14)
- `chromosomeId: String`
- `genes: List<GeneModel>` — each gene = one class assignment
- `fitness: double` — `[0.0, 1.0]`, higher = better
- `hardViolations: int`
- `softPenalty: int`
- `isFeasible: boolean`

### 2.3 Gene (`GeneModel` — implemented in Phase 14)
- `geneId: String`
- `subjectId: String`
- `facultyId: String`
- `roomId: String`
- `sectionId: String`
- `batchId: String` (optional)
- `dayOfWeek: DayOfWeek`
- `timeSlotId: String`

---

## 3. Planned Algorithm Strategies

### 3.1 Fitness Function (`FitnessCalculator` — Phase 14)
```
fitness = 1 / (1 + hardPenalty * 10000 + softPenalty)
```
- **Hard Penalty**: Each hard violation adds a massive penalty making the chromosome unfit.
- **Soft Penalty**: Each soft violation applies weighted penalty from `ConstraintWeight`.

### 3.2 Selection (`SelectionStrategy` — Phase 14)
| Strategy | Description |
|---|---|
| Tournament Selection | Pick k random chromosomes, select best |
| Roulette Wheel Selection | Probability proportional to fitness score |

### 3.3 Crossover (`CrossoverStrategy` — Phase 14)
| Strategy | Description |
|---|---|
| One-Point Crossover | Split gene list at random point, swap tails |
| Uniform Crossover | Each gene randomly inherited from parent 1 or 2 |

### 3.4 Mutation (`MutationStrategy` — Phase 14)
| Strategy | Description |
|---|---|
| Random Slot Swap | Swap time slot of two random genes |
| Room Swap | Assign different valid room to a gene |
| Faculty Swap | Reassign a qualified alternate faculty |

### 3.5 Repair Strategy
Post-crossover/mutation constraint repair:
- Detect and resolve faculty double-booking by finding alternate slot
- Detect and resolve room conflicts by reassigning compatible room

### 3.6 Parallel Execution
- Use Java `ForkJoinPool` or `CompletableFuture` for parallel fitness evaluation
- Each generation's chromosome fitness computed concurrently

---

## 4. Phase 14 Planned Services

| Class | Purpose |
|---|---|
| `GeneticAlgorithmService` | Orchestrates GA lifecycle |
| `GeneticAlgorithmServiceImpl` | Implementation of GA loop |
| `TournamentSelectionStrategy` | Tournament parent selection |
| `UniformCrossoverStrategy` | Uniform gene crossover |
| `RandomSlotMutationStrategy` | Time slot mutation |
| `ConstraintRepairService` | Fixes hard violations post-mutation |
| `PopulationInitializerService` | Generates random feasible initial chromosomes |

---

## 5. Phase 14 REST Endpoints (Planned)

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/engine/generate` | Trigger AI schedule generation |
| `GET` | `/api/v1/engine/status/{jobId}` | Check generation job progress |
| `GET` | `/api/v1/engine/result/{timetableId}` | Retrieve best generated solution |

---

> [!NOTE]
> All interfaces (`SchedulingEngine`, `ConstraintEvaluator`, `FitnessCalculator`, `PopulationManager`, `ChromosomeModel`, `GeneModel`, `MutationStrategy`, `CrossoverStrategy`, `SelectionStrategy`) are defined in Phase 13 as placeholder contracts. Phase 14 will inject production implementations using Spring's `@Service` and `@Qualifier` annotations.
