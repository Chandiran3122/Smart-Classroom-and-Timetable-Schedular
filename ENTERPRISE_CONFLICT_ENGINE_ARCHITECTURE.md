# Enterprise Conflict Management & Auto-Repair Architecture

## 1. System Architecture

```mermaid
graph TD
    A[Client Request / Schedule Change] -->|POST /api/v1/conflicts/detect| B[EnterpriseConflictController]
    B --> C[ConflictDetectionServiceImpl]
    C --> D[ConflictDetectionChain]
    
    subgraph Detection Chain
        D --> E[FacultyConflictDetector]
        D --> F[RoomConflictDetector]
        D --> G[SectionConflictDetector]
        D --> H[Capacity & Equipment Detectors]
    end
    
    C --> I[ConflictSummaryResponse & Health Score]
    
    B -->|POST /api/v1/conflicts/repair| J[ConflictRepairServiceImpl]
    J --> K{ConflictRepairStrategy Registry}
    K --> L[RoomReassignmentRepairStrategy]
    K --> M[FacultyReassignmentRepairStrategy]
    K --> N[TimeSlotSwapRepairStrategy]
    
    L --> O[(timetable_entries)]
    M --> O
    N --> O
```

---

## 2. Conflict Severity Mapping

| Category | Severity | Code | Priority Weight | Description |
|---|---|---|---|---|
| `FACULTY_SIMULTANEOUS` | `CRITICAL` | `HC-001` | 100 | Faculty double-booked simultaneously |
| `STUDENT_SECTION_OVERLAP` | `CRITICAL` | `HC-002` | 100 | Section double-booked in multiple sessions |
| `ROOM_DOUBLE_BOOKING` | `CRITICAL` | `HC-003` | 100 | Room double-booked by multiple classes |
| `CAPACITY_EXCEEDED` | `HIGH` | `HC-004` | 75 | Class size exceeds room seating capacity |
| `FACULTY_AVAILABILITY` | `HIGH` | `HC-005` | 75 | Class scheduled outside faculty availability |

---

## 3. Auto-Repair Strategies (`ConflictRepairStrategy`)

1. **Room Reassignment (`ROOM_REASSIGNMENT`)**: Reassigns conflicting class to an available room.
2. **Faculty Reassignment (`FACULTY_REASSIGNMENT`)**: Reassigns conflicting class to an alternate qualified instructor.
3. **Time Slot Swap (`TIME_SLOT_SWAP`)**: Swaps time slot of conflicting session to an unallocated slot.

---

## 4. REST API Documentation

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/conflicts/detect` | Run real-time conflict detection scan |
| `GET` | `/api/v1/conflicts/summary/{timetableId}` | Retrieve conflict summary & health score |
| `POST` | `/api/v1/conflicts/repair` | Execute targeted conflict repair strategy |
| `POST` | `/api/v1/conflicts/auto-repair/{timetableId}` | Automatically repair all resolvable conflicts |
| `GET` | `/api/v1/conflicts/compare/{timetableId}` | Compare two timetable version revisions |
