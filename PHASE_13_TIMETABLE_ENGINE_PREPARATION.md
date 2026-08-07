# Phase 13 Preparation Blueprint: Timetable Engine Foundation & Optimization

## 1. Executive Summary
Phase 13 will introduce the core **Timetable Engine Foundation**, constraint solvers, scheduling algorithms, conflict detection matrices, penalty scoring functions, and automated schedule generation pipelines for university semesters, sections, faculty, and rooms.

---

## 2. Planned Domain Entities

### 2.1 `TimetableScheduleEntity`
- `id`, `tenantId`, `academicTermId`, `scheduleName`, `status` (`DRAFT`, `PUBLISHED`, `ARCHIVED`), `totalHardConstraintViolations`, `totalSoftPenaltyScore`, `generatedAt`, audit fields.

### 2.2 `TimetableSlotEntity`
- `id`, `tenantId`, `scheduleId`, `dayOfWeek`, `startTime`, `endTime`, `subjectId`, `facultyId`, `roomId`, `sectionId`, `batchId`, `isLocked`, audit fields.

### 2.3 `ConstraintViolationLogEntity`
- `id`, `tenantId`, `scheduleId`, `constraintType` (`HARD_CONFLICT`, `SOFT_PENALTY`), `ruleName`, `description`, `penaltyScore`, `involvedEntityIdsJson`.

---

## 3. Planned DTOs & Models
- `TimetableScheduleCreateRequest`, `TimetableScheduleResponse`, `TimetableSlotResponse`
- `ScheduleGenerationRequest`, `ScheduleOptimizationResult`
- **Constraint Models**: `FacultyConflictModel`, `RoomOverlapModel`, `StudentGroupClashModel`, `ConsecutiveLecturesModel`.
- **Scheduling Models**: `TimetableChromosome`, `TimetableGene`, `GeneticAlgorithmConfig`, `ConstraintWeightConfig`.

---

## 4. Planned Repositories
- `TimetableScheduleRepository`, `TimetableSlotRepository`, `ConstraintViolationLogRepository`.

---

## 5. Planned Services
- `TimetableEngineService` / `TimetableEngineServiceImpl`
- `HardConstraintValidatorService` / `HardConstraintValidatorServiceImpl`
- `SoftConstraintScorerService` / `SoftConstraintScorerServiceImpl`
- `GeneticAlgorithmSolverService` / `GeneticAlgorithmSolverServiceImpl`

---

## 6. Planned REST Controllers
- `TimetableScheduleController` (`/api/v1/schedules`)
- `TimetableEngineController` (`/api/v1/engine/generate`)

---

## 7. Constraint & Business Rules Matrix
1. **Hard Constraints (Zero Tolerance)**:
   - Faculty cannot be assigned to multiple rooms at the same time.
   - Room cannot be assigned to multiple sections at the same time.
   - Student section cannot attend multiple classes simultaneously.
   - Room seating capacity must be >= section size.
   - Room type must match subject requirement (e.g. computer lab for programming).
   - Rooms under maintenance cannot be assigned.
2. **Soft Constraints (Optimization Penalties)**:
   - Minimize faculty gaps between lectures.
   - Honor faculty shift preferences (Morning vs Afternoon).
   - Evenly distribute heavy subjects across week days.

---

## 8. Note
> [!IMPORTANT]
> This is a preparation blueprint for Phase 13. No code execution or timetable engine generation logic has been executed in Phase 12.
