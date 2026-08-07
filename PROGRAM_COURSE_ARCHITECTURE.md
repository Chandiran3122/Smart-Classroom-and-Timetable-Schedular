# Enterprise Program & Course Management Architecture Specification

## Overview
This document specifies the software architecture, class relationships, sequence diagrams, state activity transitions, and REST API catalog for **Phase 7: Enterprise Program & Course Management** of the **AI-Powered Smart Classroom & Timetable Scheduler**.

---

## 1. Class Diagram Architecture

```mermaid
classDiagram
    class ProgramEntity {
        +String id
        +String tenantId
        +String departmentId
        +String code
        +String name
        +String shortName
        +String description
        +ProgramLevel programLevel
        +Integer duration
        +DurationUnit durationUnit
        +Integer creditsRequired
        +String coordinatorUserId
        +ProgramCourseStatus status
        +Boolean isDeleted
        +LocalDateTime deletedAt
        +String deletedBy
        +Long version
    }

    class CourseEntity {
        +String id
        +String tenantId
        +String departmentId
        +String programId
        +String code
        +String name
        +String shortName
        +Integer credits
        +CourseType courseType
        +Integer theoryHours
        +Integer practicalHours
        +Integer tutorialHours
        +String description
        +ProgramCourseStatus status
        +Boolean isDeleted
        +LocalDateTime deletedAt
        +String deletedBy
        +Long version
    }

    class ProgramLevel {
        <<enumeration>>
        DIPLOMA
        UG
        PG
        INTEGRATED
        RESEARCH
        CERTIFICATE
        DOCTORAL
    }

    class CourseType {
        <<enumeration>>
        CORE
        ELECTIVE
        LAB
        SEMINAR
        PROJECT
        INTERNSHIP
        WORKSHOP
        OPEN_ELECTIVE
    }

    ProgramEntity "1" -- "*" CourseEntity : contains
    ProgramEntity "1" -- "1" ProgramLevel
    CourseEntity "1" -- "1" CourseType
```

---

## 2. Program & Course Creation Sequence Diagram

```mermaid
sequenceDiagram
    autonumber
    actor Admin as College Admin / Super Admin
    participant PCtrl as ProgramController
    participant PSvc as ProgramServiceImpl
    participant PRepo as ProgramRepository
    participant CCtrl as CourseController
    participant CSvc as CourseServiceImpl
    participant CRepo as CourseRepository

    Admin->>PCtrl: POST /api/v1/programs (ProgramCreateRequest)
    PCtrl->>PSvc: createProgram(tenantId, currentUserId, request)
    PSvc->>PRepo: save(ProgramEntity)
    PRepo-->>PSvc: Saved ProgramEntity
    PSvc-->>PCtrl: ProgramResponse
    PCtrl-->>Admin: 201 Created

    Admin->>CCtrl: POST /api/v1/courses (CourseCreateRequest)
    CCtrl->>CSvc: createCourse(tenantId, currentUserId, request)
    CSvc->>CRepo: save(CourseEntity)
    CRepo-->>CSvc: Saved CourseEntity
    CSvc-->>CCtrl: CourseResponse
    CCtrl-->>Admin: 201 Created
```

---

## 3. Curriculum Hierarchy Structure

```mermaid
graph TD
    Institution["Institution (Tenant)"] --> Department["Department"]
    Department --> Program["Degree Program (UG/PG/Doctoral)"]
    Program --> Course["Course (Core/Elective/Lab)"]
    Course --> Subject["Subject (Theory/Practical) - Phase 8+"]
```

---

## 4. REST API Endpoint Catalog

### Program APIs (`/api/v1/programs`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/programs` | `POST` | Super Admin, College Admin | Create degree program |
| `/api/v1/programs/{id}` | `PUT` | Super Admin, College Admin, HOD | Update degree program |
| `/api/v1/programs/{id}` | `DELETE` | Super Admin, College Admin | Soft-delete degree program |
| `/api/v1/programs/{id}/restore` | `POST` | Super Admin, College Admin | Restore soft-deleted program |
| `/api/v1/programs/{id}/activate` | `POST` | Super Admin, College Admin | Activate degree program |
| `/api/v1/programs/{id}/deactivate` | `POST` | Super Admin, College Admin | Deactivate degree program |
| `/api/v1/programs/{id}/archive` | `POST` | Super Admin, College Admin | Archive degree program |
| `/api/v1/programs/{id}` | `GET` | Super Admin, College Admin, HOD | Get program by ID |
| `/api/v1/programs/code/{code}` | `GET` | Super Admin, College Admin, HOD | Get program by code |
| `/api/v1/programs` | `GET` | Super Admin, College Admin, HOD | List all programs |
| `/api/v1/programs/department/{departmentId}` | `GET` | Super Admin, College Admin, HOD | List programs by department |
| `/api/v1/programs/search` | `POST` | Super Admin, College Admin, HOD | Multi-criteria specification search |

### Course APIs (`/api/v1/courses`)
| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/courses` | `POST` | Super Admin, College Admin, HOD | Create course |
| `/api/v1/courses/{id}` | `PUT` | Super Admin, College Admin, HOD | Update course |
| `/api/v1/courses/{id}` | `DELETE` | Super Admin, College Admin | Soft-delete course |
| `/api/v1/courses/{id}/restore` | `POST` | Super Admin, College Admin | Restore soft-deleted course |
| `/api/v1/courses/{id}/activate` | `POST` | Super Admin, College Admin, HOD | Activate course |
| `/api/v1/courses/{id}/deactivate` | `POST` | Super Admin, College Admin, HOD | Deactivate course |
| `/api/v1/courses/{id}/archive` | `POST` | Super Admin, College Admin | Archive course |
| `/api/v1/courses/{id}` | `GET` | Super Admin, College Admin, HOD | Get course by ID |
| `/api/v1/courses/code/{code}` | `GET` | Super Admin, College Admin, HOD | Get course by code |
| `/api/v1/courses` | `GET` | Super Admin, College Admin, HOD | List all courses |
| `/api/v1/courses/program/{programId}` | `GET` | Super Admin, College Admin, HOD | List courses by program |
| `/api/v1/courses/department/{departmentId}` | `GET` | Super Admin, College Admin, HOD | List courses by department |
| `/api/v1/courses/search` | `POST` | Super Admin, College Admin, HOD | Multi-criteria specification search |
