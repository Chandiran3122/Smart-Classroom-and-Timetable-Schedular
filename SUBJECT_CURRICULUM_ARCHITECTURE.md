# Enterprise Subject, Curriculum & Elective Management Architecture Specification

## Overview
This document specifies the software architecture, class relationships, sequence diagrams, ER diagrams, state activity diagrams, and REST API catalog for **Phase 9: Enterprise Subject, Curriculum & Elective Management** of the **AI-Powered Smart Classroom & Timetable Scheduler**.

---

## 1. Class Diagram Architecture

```mermaid
classDiagram
    class SubjectEntity {
        +String id
        +String tenantId
        +String departmentId
        +String programId
        +String semesterId
        +String academicTermId
        +String code
        +String name
        +String shortName
        +Integer credits
        +Integer lectureHoursPerWeek
        +Integer tutorialHoursPerWeek
        +Integer practicalHoursPerWeek
        +Integer totalWeeklyHours
        +SubjectCategory subjectCategory
        +SubjectType subjectType
        +DifficultyLevel difficultyLevel
        +Boolean requiresLaboratory
        +StructureStatus status
    }

    class CurriculumEntity {
        +String id
        +String tenantId
        +String departmentId
        +String programId
        +String code
        +String name
        +String academicRegulation
        +LocalDate effectiveFrom
        +LocalDate effectiveTo
        +Integer totalCredits
        +CurriculumStatus status
        +Integer versionNumber
    }

    class CurriculumSubjectEntity {
        +String id
        +String curriculumId
        +String semesterId
        +String subjectId
        +Integer semesterNumber
        +Integer credits
        +Integer lectureHours
        +Integer tutorialHours
        +Integer practicalHours
        +Boolean isMandatory
        +String evaluationSchemeJson
    }

    class SubjectPrerequisiteEntity {
        +String id
        +String tenantId
        +String subjectId
        +String prerequisiteSubjectId
        +PrerequisiteType prerequisiteType
        +String minimumGrade
        +Boolean isMandatory
    }

    class ElectiveGroupEntity {
        +String id
        +String tenantId
        +String curriculumId
        +String semesterId
        +String code
        +String name
        +ElectiveType electiveType
        +Integer minimumSelection
        +Integer maximumSelection
        +Integer totalCredits
        +StructureStatus status
    }

    CurriculumEntity "1" -- "*" CurriculumSubjectEntity
    SubjectEntity "1" -- "*" CurriculumSubjectEntity
    SubjectEntity "1" -- "*" SubjectPrerequisiteEntity : target
    SubjectEntity "1" -- "*" SubjectPrerequisiteEntity : prerequisite
    CurriculumEntity "1" -- "*" ElectiveGroupEntity
    ElectiveGroupEntity "*" -- "*" SubjectEntity
```

---

## 2. Subject & Curriculum ER Diagram

```mermaid
erDiagram
    DEPARTMENTS ||--o{ SUBJECTS : "catalogs"
    PROGRAMS ||--o{ CURRICULUMS : "governs"
    CURRICULUMS ||--o{ CURRICULUM_SUBJECTS : "contains"
    SEMESTERS ||--o{ CURRICULUM_SUBJECTS : "schedules"
    SUBJECTS ||--o{ CURRICULUM_SUBJECTS : "mapped_in"
    SUBJECTS ||--o{ SUBJECT_PREREQUISITES : "requires"
    CURRICULUMS ||--o{ ELECTIVE_GROUPS : "configures"
    ELECTIVE_GROUPS ||--o{ ELECTIVE_GROUP_SUBJECTS : "pools"
    SUBJECTS ||--o{ ELECTIVE_GROUP_SUBJECTS : "included_in"
```

---

## 3. Prerequisite Validation Sequence Diagram (DFS Cycle Detection)

```mermaid
sequenceDiagram
    autonumber
    actor Admin as College Admin / HOD
    participant PrereqCtrl as PrerequisiteController
    participant PrereqService as PrerequisiteServiceImpl
    participant Repo as SubjectPrerequisiteRepository

    Admin->>PrereqCtrl: POST /api/v1/prerequisites (PrerequisiteCreateRequest)
    PrereqCtrl->>PrereqService: addPrerequisite(tenantId, userId, request)
    PrereqService->>Repo: findByTenantId(tenantId)
    Repo-->>PrereqService: List<SubjectPrerequisiteEntity>
    PrereqService->>PrereqService: DFS Graph Cycle Check (createsCycle)
    alt Cycle Detected
        PrereqService-->>Admin: 400 Bad Request ("Circular prerequisite dependency detected")
    else Graph is Acyclic (DAG)
        PrereqService->>Repo: save(SubjectPrerequisiteEntity)
        Repo-->>PrereqService: SubjectPrerequisiteEntity
        PrereqService-->>Admin: 201 Created (PrerequisiteResponse)
    end
```

---

## 4. Curriculum Structure Activity Flow

```mermaid
stateDiagram-v2
    [*] --> Draft : Create Curriculum (v1)
    Draft --> Active : Activate & Add Subjects
    Active --> Active : Map Semester Subjects & Elective Groups
    Active --> VersionUpdate : Change Regulation / Credits
    VersionUpdate --> Active : Increment Version (v2)
    Active --> Deprecated : Regulation Sunset Date Reached
    Deprecated --> Archived : Soft-Delete / Archive
    Archived --> [*]
```

---

## 5. REST API Endpoint Catalog

### Subject APIs (`/api/v1/subjects`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/subjects` | `POST` | Super Admin, Admin, HOD | Create new subject |
| `/api/v1/subjects/{id}` | `PUT` | Super Admin, Admin, HOD | Update subject details |
| `/api/v1/subjects/{id}` | `DELETE` | Super Admin, Admin | Soft-delete subject |
| `/api/v1/subjects/{id}/restore` | `POST` | Super Admin, Admin | Restore soft-deleted subject |
| `/api/v1/subjects/{id}/activate` | `POST` | Super Admin, Admin, HOD | Activate subject |
| `/api/v1/subjects/{id}/deactivate` | `POST` | Super Admin, Admin, HOD | Deactivate subject |
| `/api/v1/subjects/{id}` | `GET` | Super Admin, Admin, HOD | Get subject by ID |
| `/api/v1/subjects/code/{code}` | `GET` | Super Admin, Admin, HOD | Get subject by code |
| `/api/v1/subjects` | `GET` | Super Admin, Admin, HOD | List all active subjects |
| `/api/v1/subjects/department/{deptId}` | `GET` | Super Admin, Admin, HOD | List subjects by department |
| `/api/v1/subjects/search` | `POST` | Super Admin, Admin, HOD | Specification search & filter |

### Curriculum APIs (`/api/v1/curriculums`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/curriculums` | `POST` | Super Admin, Admin, HOD | Create curriculum regulation |
| `/api/v1/curriculums/{id}` | `PUT` | Super Admin, Admin, HOD | Update curriculum details |
| `/api/v1/curriculums/{id}` | `DELETE` | Super Admin, Admin | Soft-delete curriculum |
| `/api/v1/curriculums/{id}/restore` | `POST` | Super Admin, Admin | Restore soft-deleted curriculum |
| `/api/v1/curriculums/{id}/subjects` | `POST` | Super Admin, Admin, HOD | Add subject to semester track |
| `/api/v1/curriculums/{id}/subjects/{subjectId}` | `DELETE` | Super Admin, Admin, HOD | Remove subject from track |
| `/api/v1/curriculums/{id}` | `GET` | Super Admin, Admin, HOD | Get curriculum by ID |
| `/api/v1/curriculums/code/{code}` | `GET` | Super Admin, Admin, HOD | Get curriculum by code |
| `/api/v1/curriculums` | `GET` | Super Admin, Admin, HOD | List all curriculums |
| `/api/v1/curriculums/program/{programId}` | `GET` | Super Admin, Admin, HOD | List curriculums by program |
| `/api/v1/curriculums/search` | `POST` | Super Admin, Admin, HOD | Specification search & filter |

### Prerequisite APIs (`/api/v1/prerequisites`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/prerequisites` | `POST` | Super Admin, Admin, HOD | Add prerequisite (DAG checked) |
| `/api/v1/prerequisites/{subjectId}/{prereqId}` | `DELETE` | Super Admin, Admin, HOD | Remove prerequisite |
| `/api/v1/prerequisites/subject/{subjectId}` | `GET` | Super Admin, Admin, HOD | Get prerequisites for subject |
| `/api/v1/prerequisites/dependents/{subjectId}` | `GET` | Super Admin, Admin, HOD | Get dependent subjects |
| `/api/v1/prerequisites` | `GET` | Super Admin, Admin, HOD | List all prerequisite rules |

### Elective Group APIs (`/api/v1/electives`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/electives` | `POST` | Super Admin, Admin, HOD | Create elective group |
| `/api/v1/electives/{id}` | `PUT` | Super Admin, Admin, HOD | Update elective group |
| `/api/v1/electives/{id}` | `DELETE` | Super Admin, Admin | Soft-delete elective group |
| `/api/v1/electives/{id}/restore` | `POST` | Super Admin, Admin | Restore soft-deleted group |
| `/api/v1/electives/{id}` | `GET` | Super Admin, Admin, HOD | Get elective group by ID |
| `/api/v1/electives/code/{code}` | `GET` | Super Admin, Admin, HOD | Get elective group by code |
| `/api/v1/electives` | `GET` | Super Admin, Admin, HOD | List all elective groups |
| `/api/v1/electives/curriculum/{currId}` | `GET` | Super Admin, Admin, HOD | List groups by curriculum |
| `/api/v1/electives/search` | `POST` | Super Admin, Admin, HOD | Specification search & filter |

---

## 6. Key Business Rules
- **BR-SUB-01**: Subject codes must be unique per institutional tenant.
- **BR-SUB-02**: Total weekly teaching hours must equal `lectureHours + tutorialHours + practicalHours`.
- **BR-PREREQ-01**: Prerequisite relationships must form a Directed Acyclic Graph (DAG). Any circular loops cause instant rejection.
- **BR-CURR-01**: Adding a subject to a semester track cannot cause total semester credits to exceed the semester's configured `maxCredits`.
- **BR-CURR-02**: Evaluation schemes must have an exact 100% total weightage sum across internal assessments, assignments, quizzes, practicals, projects, seminars, and end-semester exams.
- **BR-ELEC-01**: `minimumSelection` cannot exceed `maximumSelection` in elective group bounds.
