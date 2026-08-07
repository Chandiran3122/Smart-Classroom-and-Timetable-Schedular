# Enterprise Faculty & Workload Management Architecture Specification

## Overview
This document specifies the software architecture, entity relationships, class diagrams, sequence diagrams, activity flows, and REST API catalog for **Phase 10: Enterprise Faculty Management & Workload Module** of the **AI-Powered Smart Classroom & Timetable Scheduler**.

---

## 1. Class Diagram Architecture

```mermaid
classDiagram
    class FacultyEntity {
        +String id
        +String tenantId
        +String employeeCode
        +String fullName
        +String email
        +String phoneNumber
        +Designation designation
        +EmploymentType employmentType
        +String departmentId
        +EmploymentStatus employmentStatus
        +Integer experienceYears
    }

    class FacultyQualificationEntity {
        +String id
        +String facultyId
        +QualificationType qualificationType
        +String degreeName
        +String institutionName
        +Integer yearOfPassing
    }

    class FacultySubjectEntity {
        +String id
        +String facultyId
        +String subjectId
        +TeachingPriority teachingPriority
        +Boolean isQualified
        +Boolean minQualificationMet
        +Integer maxTeachingHoursPerWeek
    }

    class FacultyAvailabilityEntity {
        +String id
        +String facultyId
        +DayOfWeek dayOfWeek
        +LocalTime startTime
        +LocalTime endTime
        +AvailabilityType availabilityType
        +Boolean isRecurring
    }

    class FacultyPreferenceEntity {
        +String id
        +String facultyId
        +TimeSlotPreference preferredShift
        +Integer maxConsecutiveClasses
        +Integer maxDailyClasses
        +Integer maxContinuousHours
    }

    class FacultyWorkloadEntity {
        +String id
        +String facultyId
        +Integer maxWeeklyHours
        +Integer minWeeklyHours
        +Integer lectureHours
        +Integer labHours
        +Integer tutorialHours
        +Integer adminHours
        +Integer currentAssignedHours
        +Integer remainingCapacity
        +Boolean isOverloaded
    }

    class FacultyMentorshipEntity {
        +String id
        +String facultyId
        +String batchId
        +String sectionId
        +Integer maxMentees
        +Integer currentMentees
    }

    FacultyEntity "1" -- "*" FacultyQualificationEntity
    FacultyEntity "1" -- "*" FacultySubjectEntity
    FacultyEntity "1" -- "*" FacultyAvailabilityEntity
    FacultyEntity "1" -- "1" FacultyPreferenceEntity
    FacultyEntity "1" -- "1" FacultyWorkloadEntity
    FacultyEntity "1" -- "*" FacultyMentorshipEntity
```

---

## 2. ER Diagram

```mermaid
erDiagram
    DEPARTMENTS ||--o{ FACULTIES : "employs"
    FACULTIES ||--o{ FACULTY_QUALIFICATIONS : "holds"
    FACULTIES ||--o{ FACULTY_SUBJECT_MAPPINGS : "teaches"
    SUBJECTS ||--o{ FACULTY_SUBJECT_MAPPINGS : "assigned_to"
    FACULTIES ||--o{ FACULTY_AVAILABILITIES : "specifies"
    FACULTIES ||--o1 FACULTY_PREFERENCES : "configures"
    FACULTIES ||--o1 FACULTY_WORKLOADS : "tracks"
    FACULTIES ||--o{ FACULTY_MENTORSHIPS : "advises"
```

---

## 3. Workload Calculation Flow

```mermaid
flowchart TD
    A[Trigger Workload Update] --> B[Fetch Faculty Assigned Hours]
    B --> C[Sum = Lecture + Lab + Tutorial + Admin + Research + Mentoring]
    C --> D[Compute Capacity = MaxWeeklyHours - Sum]
    D --> E{Sum > MaxWeeklyHours?}
    E -- Yes --> F[Set isOverloaded = TRUE, RemainingCapacity = 0]
    E -- No --> G[Set isOverloaded = FALSE, RemainingCapacity = Capacity]
    F --> H[Persist FacultyWorkloadEntity]
    G --> H
    H --> I[Emit Workload Matrix to AI Timetable Engine]
```

---

## 4. Availability & Scheduling Constraint Flow

```mermaid
sequenceDiagram
    autonumber
    actor HOD as HOD / System Admin
    participant FacultyCtrl as FacultyController
    participant FacultySvc as FacultyServiceImpl
    participant WorkloadRepo as FacultyWorkloadRepository
    participant AvailRepo as FacultyAvailabilityRepository
    participant PrefRepo as FacultyPreferenceRepository

    HOD->>FacultyCtrl: GET /api/v1/faculty/{id}/ai-constraint-model
    FacultyCtrl->>FacultySvc: getFacultyConstraintModel(facultyId)
    FacultySvc->>AvailRepo: findByFacultyId(facultyId)
    FacultySvc->>WorkloadRepo: findByFacultyId(facultyId)
    FacultySvc->>PrefRepo: findByFacultyId(facultyId)
    FacultySvc-->>FacultyCtrl: FacultyConstraintModel (Availability + Workload + Preference Matrices)
    FacultyCtrl-->>HOD: 200 OK (Reusable AI Scheduling Object)
```

---

## 5. REST API Catalog

### Faculty Profiles (`/api/v1/faculty`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/faculty` | `POST` | Super Admin, Admin, HOD | Onboard new faculty profile |
| `/api/v1/faculty/{id}` | `PUT` | Super Admin, Admin, HOD | Update faculty profile |
| `/api/v1/faculty/{id}` | `DELETE` | Super Admin, Admin | Soft-delete faculty profile |
| `/api/v1/faculty/{id}/restore` | `POST` | Super Admin, Admin | Restore faculty profile |
| `/api/v1/faculty/{id}/status` | `PATCH` | Super Admin, Admin, HOD | Update employment status |
| `/api/v1/faculty/{id}` | `GET` | Super Admin, Admin, HOD | Get profile by ID |
| `/api/v1/faculty/code/{code}` | `GET` | Super Admin, Admin, HOD | Get profile by employee code |
| `/api/v1/faculty` | `GET` | Super Admin, Admin, HOD | List all faculty profiles |
| `/api/v1/faculty/department/{deptId}` | `GET` | Super Admin, Admin, HOD | List faculty by department |
| `/api/v1/faculty/search` | `POST` | Super Admin, Admin, HOD | Specification multi-criteria search |
| `/api/v1/faculty/{id}/ai-constraint-model` | `GET` | Super Admin, Admin, HOD | Get AI constraint model |
| `/api/v1/faculty/{id}/ai-eligibility-model` | `GET` | Super Admin, Admin, HOD | Get AI teaching eligibility model |

### Qualifications (`/api/v1/faculty/qualifications`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/faculty/qualifications/faculty/{facId}` | `POST` | Admin, HOD, Faculty | Add qualification |
| `/api/v1/faculty/qualifications/{id}` | `PUT` | Admin, HOD, Faculty | Update qualification |
| `/api/v1/faculty/qualifications/{id}` | `DELETE` | Admin, HOD | Delete qualification |
| `/api/v1/faculty/qualifications/faculty/{facId}` | `GET` | Admin, HOD, Faculty | List faculty qualifications |

### Subject Eligibility (`/api/v1/faculty/subject-eligibility`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/faculty/subject-eligibility/faculty/{facId}` | `POST` | Admin, HOD | Map subject eligibility |
| `/api/v1/faculty/subject-eligibility/{id}` | `PUT` | Admin, HOD | Update mapping priority/hours |
| `/api/v1/faculty/subject-eligibility/faculty/{facId}/subject/{subId}` | `DELETE` | Admin, HOD | Remove subject mapping |
| `/api/v1/faculty/subject-eligibility/faculty/{facId}` | `GET` | Admin, HOD | List subjects for faculty |
| `/api/v1/faculty/subject-eligibility/subject/{subId}` | `GET` | Admin, HOD | List faculty for subject |

### Availability (`/api/v1/faculty/availability`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/faculty/availability/faculty/{facId}` | `POST` | Admin, HOD, Faculty | Add availability time slot |
| `/api/v1/faculty/availability/{id}` | `PUT` | Admin, HOD, Faculty | Update availability slot |
| `/api/v1/faculty/availability/{id}` | `DELETE` | Admin, HOD, Faculty | Delete availability slot |
| `/api/v1/faculty/availability/faculty/{facId}` | `GET` | Admin, HOD, Faculty | Get availability grid |
| `/api/v1/faculty/availability/faculty/{facId}/clear` | `DELETE` | Admin, HOD | Clear availability grid |

### Workload (`/api/v1/faculty/workload`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/faculty/workload/faculty/{facId}` | `GET` | Admin, HOD | Get workload metrics |
| `/api/v1/faculty/workload/faculty/{facId}/breakdown` | `PUT` | Admin, HOD | Update hours breakdown |
| `/api/v1/faculty/workload/faculty/{facId}/bounds` | `PUT` | Admin, HOD | Set min/max weekly hours |
| `/api/v1/faculty/workload/overloaded` | `GET` | Admin, HOD | List overloaded faculty |

### Mentorship (`/api/v1/faculty/mentorship`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/faculty/mentorship/faculty/{facId}` | `POST` | Admin, HOD | Assign mentorship role |
| `/api/v1/faculty/mentorship/{id}` | `PUT` | Admin, HOD | Update mentorship role |
| `/api/v1/faculty/mentorship/{id}` | `DELETE` | Admin, HOD | Remove mentorship role |
| `/api/v1/faculty/mentorship/faculty/{facId}` | `GET` | Admin, HOD | List faculty mentorships |
| `/api/v1/faculty/mentorship/batch/{batchId}` | `GET` | Admin, HOD | List batch mentors |

---

## 6. Key Business Rules
- **BR-FAC-01**: Employee codes and email addresses must be unique within an institutional tenant.
- **BR-FAC-02**: Minimum weekly workload hours cannot exceed maximum weekly workload hours.
- **BR-FAC-03**: Total assigned teaching + lab + tutorial + admin + research + mentoring hours exceeding `maxWeeklyHours` marks the faculty profile as `isOverloaded = true`.
- **BR-FAC-04**: Availability slots with `startTime >= endTime` are strictly rejected.
- **BR-FAC-05**: Faculty members cannot be mapped to the same subject multiple times.
