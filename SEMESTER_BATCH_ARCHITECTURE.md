# Enterprise Semester, Academic Term, Section & Batch Management Architecture Specification

## Overview
This document specifies the software architecture, class relationships, sequence diagrams, ER diagrams, state activity diagrams, and REST API catalog for **Phase 8: Enterprise Semester, Academic Term, Section & Batch Management** of the **AI-Powered Smart Classroom & Timetable Scheduler**.

---

## 1. Class Diagram Architecture

```mermaid
classDiagram
    class AcademicTermEntity {
        +String id
        +String tenantId
        +String academicYearId
        +String code
        +String name
        +LocalDate startDate
        +LocalDate endDate
        +TermType termType
        +Boolean isCurrent
        +StructureStatus status
    }

    class SemesterEntity {
        +String id
        +String tenantId
        +String programId
        +String academicTermId
        +Integer semesterNumber
        +String name
        +Integer duration
        +LocalDate startDate
        +LocalDate endDate
        +Integer maxCredits
        +Integer minCredits
        +StructureStatus status
    }

    class SectionEntity {
        +String id
        +String tenantId
        +String departmentId
        +String programId
        +String semesterId
        +String academicYearId
        +String code
        +String name
        +Integer maxCapacity
        +Integer currentCapacity
        +StructureStatus status
    }

    class BatchEntity {
        +String id
        +String tenantId
        +String departmentId
        +String programId
        +String semesterId
        +String sectionId
        +String code
        +String name
        +Integer admissionYear
        +Integer graduationYear
        +Integer currentStrength
        +Integer maxStrength
        +StructureStatus status
    }

    AcademicTermEntity "1" -- "*" SemesterEntity
    SemesterEntity "1" -- "*" SectionEntity
    SectionEntity "1" -- "*" BatchEntity
```

---

## 2. University Academic Hierarchy ER Diagram

```mermaid
erDiagram
    TENANTS ||--o{ ACADEMIC_YEARS : "has"
    ACADEMIC_YEARS ||--o{ ACADEMIC_TERMS : "contains"
    ACADEMIC_TERMS ||--o{ SEMESTERS : "schedules"
    PROGRAMS ||--o{ SEMESTERS : "defines"
    SEMESTERS ||--o{ SECTIONS : "divides into"
    SECTIONS ||--o{ BATCHES : "groups"
```

---

## 3. Academic Structure Sequence Diagram

```mermaid
sequenceDiagram
    autonumber
    actor Admin as College Admin / Super Admin
    participant TermCtrl as AcademicTermController
    participant SemCtrl as SemesterController
    participant SecCtrl as SectionController
    participant BatchCtrl as BatchController

    Admin->>TermCtrl: POST /api/v1/academic-terms (AcademicTermCreateRequest)
    TermCtrl-->>Admin: 201 Created (AcademicTermResponse)

    Admin->>SemCtrl: POST /api/v1/semesters (SemesterCreateRequest)
    SemCtrl-->>Admin: 201 Created (SemesterResponse)

    Admin->>SecCtrl: POST /api/v1/sections (SectionCreateRequest)
    SecCtrl-->>Admin: 201 Created (SectionResponse)

    Admin->>BatchCtrl: POST /api/v1/batches (BatchCreateRequest)
    BatchCtrl-->>Admin: 201 Created (BatchResponse)
```

---

## 4. REST API Endpoint Catalog

### Academic Term APIs (`/api/v1/academic-terms`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/academic-terms` | `POST` | Super Admin, College Admin | Create academic term |
| `/api/v1/academic-terms/{id}` | `PUT` | Super Admin, College Admin | Update academic term |
| `/api/v1/academic-terms/{id}/set-current` | `POST` | Super Admin, College Admin | Set current active term |
| `/api/v1/academic-terms/{id}` | `DELETE` | Super Admin, College Admin | Soft-delete term |
| `/api/v1/academic-terms/{id}/restore` | `POST` | Super Admin, College Admin | Restore soft-deleted term |
| `/api/v1/academic-terms/{id}` | `GET` | Super Admin, College Admin, HOD | Get term by ID |
| `/api/v1/academic-terms/current` | `GET` | Super Admin, College Admin, HOD | Get current active term |
| `/api/v1/academic-terms` | `GET` | Super Admin, College Admin, HOD | List all terms |
| `/api/v1/academic-terms/search` | `POST` | Super Admin, College Admin, HOD | Multi-criteria specification search |

### Semester APIs (`/api/v1/semesters`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/semesters` | `POST` | Super Admin, College Admin, HOD | Create semester |
| `/api/v1/semesters/{id}` | `PUT` | Super Admin, College Admin, HOD | Update semester |
| `/api/v1/semesters/{id}` | `DELETE` | Super Admin, College Admin | Soft-delete semester |
| `/api/v1/semesters/{id}/restore` | `POST` | Super Admin, College Admin | Restore soft-deleted semester |
| `/api/v1/semesters/{id}/activate` | `POST` | Super Admin, College Admin, HOD | Activate semester |
| `/api/v1/semesters/{id}/deactivate` | `POST` | Super Admin, College Admin, HOD | Deactivate semester |
| `/api/v1/semesters/{id}` | `GET` | Super Admin, College Admin, HOD | Get semester by ID |
| `/api/v1/semesters` | `GET` | Super Admin, College Admin, HOD | List all semesters |
| `/api/v1/semesters/program/{programId}` | `GET` | Super Admin, College Admin, HOD | List semesters by program |
| `/api/v1/semesters/search` | `POST` | Super Admin, College Admin, HOD | Multi-criteria specification search |

### Section APIs (`/api/v1/sections`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/sections` | `POST` | Super Admin, College Admin, HOD | Create section |
| `/api/v1/sections/{id}` | `PUT` | Super Admin, College Admin, HOD | Update section |
| `/api/v1/sections/{id}` | `DELETE` | Super Admin, College Admin | Soft-delete section |
| `/api/v1/sections/{id}/restore` | `POST` | Super Admin, College Admin | Restore soft-deleted section |
| `/api/v1/sections/{id}` | `GET` | Super Admin, College Admin, HOD | Get section by ID |
| `/api/v1/sections/code/{code}` | `GET` | Super Admin, College Admin, HOD | Get section by code |
| `/api/v1/sections` | `GET` | Super Admin, College Admin, HOD | List all sections |
| `/api/v1/sections/semester/{semesterId}` | `GET` | Super Admin, College Admin, HOD | List sections by semester |
| `/api/v1/sections/search` | `POST` | Super Admin, College Admin, HOD | Multi-criteria specification search |

### Batch APIs (`/api/v1/batches`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/batches` | `POST` | Super Admin, College Admin, HOD | Create batch |
| `/api/v1/batches/{id}` | `PUT` | Super Admin, College Admin, HOD | Update batch |
| `/api/v1/batches/{id}` | `DELETE` | Super Admin, College Admin | Soft-delete batch |
| `/api/v1/batches/{id}/restore` | `POST` | Super Admin, College Admin | Restore soft-deleted batch |
| `/api/v1/batches/{id}` | `GET` | Super Admin, College Admin, HOD | Get batch by ID |
| `/api/v1/batches/code/{code}` | `GET` | Super Admin, College Admin, HOD | Get batch by code |
| `/api/v1/batches` | `GET` | Super Admin, College Admin, HOD | List all batches |
| `/api/v1/batches/program/{programId}` | `GET` | Super Admin, College Admin, HOD | List batches by program |
| `/api/v1/batches/search` | `POST` | Super Admin, College Admin, HOD | Multi-criteria specification search |
