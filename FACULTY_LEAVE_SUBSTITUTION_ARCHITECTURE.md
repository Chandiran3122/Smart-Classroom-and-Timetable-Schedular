# Phase 16: Faculty Leave Management, Emergency Substitution & Dynamic Timetable Regeneration

## 1. System Architecture

```mermaid
graph TD
    A[Faculty / Admin API Request] -->|POST /api/v1/leaves/submit| B[FacultyLeaveController]
    B --> C[FacultyLeaveServiceImpl]
    C -->|Status: PENDING| D[(faculty_leave_requests)]
    
    E[Admin Approval] -->|POST /api/v1/leaves/{id}/approve| B
    B -->|Status: APPROVED| C
    
    C --> F[SubstituteFinderEngineImpl]
    F -->|Match by Subject & Slot| G[List of Qualified Substitute Candidates]
    
    H[Assign Substitute] -->|POST /api/v1/substitutions/assign| I[FacultySubstitutionController]
    I --> J[FacultySubstitutionServiceImpl]
    J --> K[(faculty_substitutions)]
    
    L[Room Maintenance / Event] -->|POST /api/v1/room-blockouts| M[RoomBlockoutController]
    M --> N[(room_unavailability_blockouts)]
    
    O[Dynamic Single-Day Schedule Update] -->|POST /api/v1/substitutions/regenerate-daily| P[DynamicRegenerationServiceImpl]
```

---

## 2. Leave Types & Workflow Lifecycle

- **Leave Types**: `PLANNED`, `EMERGENCY`, `SICK`, `CASUAL`, `ACADEMIC_DUTY`.
- **Status Lifecycle**: `PENDING` $\rightarrow$ `APPROVED` / `REJECTED` / `CANCELLED`.
- **Substitution Status**: `PROPOSED` $\rightarrow$ `CONFIRMED` / `DECLINED` / `AUTO_ASSIGNED`.

---

## 3. Substitute Faculty Matching Algorithm

The `SubstituteFinderEngine` evaluates potential instructors using:
1. **Subject Expertise Match**: Qualified for target subject curriculum.
2. **Time Slot Availability**: Free from teaching conflicts during specified slot & date.
3. **Workload Compliance**: Remaining weekly workload capacity within policy bounds.
4. **Suitability Score**: Ranked suitability rating ($0-100\%$).

---

## 4. REST API Documentation

| Method | Endpoint | Description | Role |
|---|---|---|---|
| `POST` | `/api/v1/leaves/submit` | Submit leave request (Planned/Emergency) | `FACULTY`, `HOD`, `ADMIN` |
| `POST` | `/api/v1/leaves/{id}/approve` | Approve pending leave request | `HOD`, `ADMIN`, `SUPER_ADMIN` |
| `POST` | `/api/v1/leaves/{id}/reject` | Reject pending leave request | `HOD`, `ADMIN`, `SUPER_ADMIN` |
| `GET` | `/api/v1/substitutions/candidates` | Query qualified substitute candidates | `HOD`, `ADMIN` |
| `POST` | `/api/v1/substitutions/assign` | Assign substitute instructor | `HOD`, `ADMIN` |
| `POST` | `/api/v1/room-blockouts` | Create room maintenance/event blockout | `ADMIN`, `SUPER_ADMIN` |
| `POST` | `/api/v1/substitutions/regenerate-daily` | Dynamically regenerate single-day timetable | `HOD`, `ADMIN` |
