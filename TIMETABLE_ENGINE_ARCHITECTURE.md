# Timetable Engine Foundation – Architecture Specification

## Phase 13 Overview
Phase 13 establishes the complete **Enterprise Timetable Engine Foundation** — every scheduling entity, versioning model, constraint interface, conflict detection pipeline, and AI engine placeholder needed for the Phase 14 Genetic Algorithm optimization solver.

---

## 1. Entity Relationship Diagram

```mermaid
erDiagram
    ACADEMIC_TERM ||--o{ TIMETABLE : "scheduled in"
    DEPARTMENT    ||--o{ TIMETABLE : "belongs to"
    SEMESTER      ||--o{ TIMETABLE : "grouped by"
    SECTION       ||--o{ TIMETABLE : "assigned to"

    TIMETABLE ||--o{ TIMETABLE_ENTRY    : "contains"
    TIMETABLE ||--o{ TIMETABLE_CONFLICT : "has violations"
    TIME_SLOT ||--o{ TIMETABLE_ENTRY    : "scheduled in"

    TIMETABLE {
        string id PK
        string tenant_id
        string semester_id FK
        string section_id FK
        int version_number
        string status
        bool is_published
        bool is_locked
    }

    TIMETABLE_ENTRY {
        string id PK
        string timetable_id FK
        string day_of_week
        string time_slot_id FK
        string subject_id
        string faculty_id
        string section_id
        string room_id
        string entry_type
    }

    TIME_SLOT {
        string id PK
        string tenant_id
        int slot_number
        time start_time
        time end_time
        string working_day
        bool is_break_slot
        bool is_lunch_slot
    }

    TIMETABLE_CONFLICT {
        string id PK
        string timetable_id FK
        string conflict_type
        string severity
        string description
        int penalty_score
    }
```

---

## 2. Constraint Architecture

```mermaid
classDiagram
    class Constraint {
        <<interface>>
        +getConstraintId() String
        +getConstraintName() String
        +getSeverity() ConstraintSeverity
        +getConstraintType() ConstraintType
        +getPriority() ConstraintPriority
        +getPenaltyScore() int
        +isEnabled() boolean
    }

    class HardConstraint {
        +getSeverity() HARD
        +getPenaltyScore() Integer.MAX_VALUE
    }

    class SoftConstraint {
        +getSeverity() SOFT
        +penaltyScore: int
    }

    Constraint <|.. HardConstraint
    Constraint <|.. SoftConstraint
```

---

## 3. Scheduling Pipeline

```
Input (TimetableCreateRequest)
    ↓
[1] TimetableService.createTimetable()   — Creates DRAFT version
    ↓
[2] ConstraintService.getHardConstraints()  — Load HC-001 to HC-008
    ConstraintService.getSoftConstraints()  — Load SC-001 to SC-006
    ↓
[3] AI Engine Placeholder (Phase 14)        — Genetic Algorithm Solver
    ↓
[4] ConflictService.detectConflicts()       — Faculty / Room / Section scan
    ↓
[5] ValidationService.validateTimetable()  — Hard + Soft totals
    ↓
[6] TimetableService.publishTimetable()    — Status: PUBLISHED
```

---

## 4. Timetable Versioning Lifecycle

```
DRAFT → VALIDATED → PUBLISHED → ARCHIVED
            ↑               |
            └───────────────┘  (rollback)
```

---

## 5. REST API Catalog

| HTTP Method | Endpoint | Description | Role Required |
|---|---|---|---|
| `POST` | `/api/v1/timetables` | Create timetable DRAFT | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `GET` | `/api/v1/timetables/{id}` | Get timetable by ID | All |
| `GET` | `/api/v1/timetables/semester/{id}` | All timetables for semester | All |
| `GET` | `/api/v1/timetables/section/{id}` | All timetables for section | All |
| `POST` | `/api/v1/timetables/{id}/publish` | Publish timetable | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `POST` | `/api/v1/timetables/{id}/archive` | Archive timetable | `SUPER_ADMIN`, `ADMIN` |
| `POST` | `/api/v1/timetables/{id}/rollback` | Rollback to DRAFT | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `POST` | `/api/v1/timetables/{id}/lock` | Lock timetable | `SUPER_ADMIN`, `ADMIN` |
| `POST` | `/api/v1/timetables/slots/bulk` | Bulk create weekly time slots | `SUPER_ADMIN`, `ADMIN` |
| `POST` | `/api/v1/timetables/conflicts/{id}/detect` | Run conflict detection scan | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `GET` | `/api/v1/timetables/conflicts/{id}/hard` | Get HARD conflicts | All |
| `POST` | `/api/v1/timetables/validation/{id}` | Run validation pipeline | All |

---

## 6. Hard Constraints (Section 8)

| ID | Constraint | Priority |
|---|---|---|
| HC-001 | Faculty Simultaneous Teaching Prevention | CRITICAL |
| HC-002 | Student Section Simultaneous Class Prevention | CRITICAL |
| HC-003 | Room Double-Booking Prevention | CRITICAL |
| HC-004 | Laboratory Capacity Validation | HIGH |
| HC-005 | Faculty Availability Validation | HIGH |
| HC-006 | Room Availability Validation | HIGH |
| HC-007 | Subject Hours Per Week Compliance | HIGH |
| HC-008 | Working Day Validation | CRITICAL |

---

## 7. Soft Constraints (Section 9)

| ID | Constraint | Penalty |
|---|---|---|
| SC-001 | Faculty Morning/Afternoon Shift Preference | 10 |
| SC-002 | Balanced Faculty Workload Distribution | 15 |
| SC-003 | Minimum Faculty Idle Hours | 5 |
| SC-004 | Faculty Preferred Room Assignment | 5 |
| SC-005 | Faculty Preferred Laboratory Assignment | 5 |
| SC-006 | Faculty Preferred Lecture Sequence | 8 |
