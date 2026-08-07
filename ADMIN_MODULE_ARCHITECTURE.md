# Enterprise Admin Module Architecture Specification

## Overview
This document specifies the software architecture, class relationships, execution diagrams, and API design for **Phase 5: Enterprise Admin Module** of the **AI-Powered Smart Classroom & Timetable Scheduler**.

---

## 1. Class Diagram Architecture

```mermaid
classDiagram
    class TenantEntity {
        +String id
        +String name
        +String code
        +String domain
        +String status
        +String logoUrl
        +String contactEmail
        +String contactPhone
        +String address
        +String website
        +String timezone
        +String locale
    }

    class AcademicYearEntity {
        +String id
        +String tenantId
        +String name
        +String code
        +LocalDate startDate
        +LocalDate endDate
        +Boolean isCurrent
        +AcademicYearStatus status
    }

    class WorkingDayConfigEntity {
        +String id
        +String tenantId
        +String dayOfWeek
        +Boolean isWorkingDay
        +LocalTime startTime
        +LocalTime endTime
        +LocalTime lunchStartTime
        +LocalTime lunchEndTime
    }

    class HolidayEntity {
        +String id
        +String tenantId
        +String name
        +LocalDate holidayDate
        +HolidayType holidayType
        +Boolean isRecurring
        +String description
    }

    class SystemSettingEntity {
        +String id
        +String tenantId
        +String settingKey
        +String settingValue
        +String description
    }

    class StoredFileEntity {
        +String id
        +String tenantId
        +String fileName
        +String originalName
        +String contentType
        +Long fileSize
        +String filePath
    }

    TenantEntity "1" -- "*" AcademicYearEntity
    TenantEntity "1" -- "*" WorkingDayConfigEntity
    TenantEntity "1" -- "*" HolidayEntity
    TenantEntity "1" -- "*" SystemSettingEntity
    TenantEntity "1" -- "*" StoredFileEntity
```

---

## 2. Academic Year Activation Sequence Diagram

```mermaid
sequenceDiagram
    autonumber
    actor Admin as College Admin / Super Admin
    participant Ctrl as AcademicYearController
    participant Svc as AcademicYearServiceImpl
    participant Repo as AcademicYearRepository
    participant DB as MySQL Database

    Admin->>Ctrl: POST /api/v1/admin/academic-years/{id}/set-current
    Ctrl->>Svc: setCurrentAcademicYear(tenantId, id)
    Svc->>Repo: findByTenantId(tenantId)
    Repo-->>Svc: List~AcademicYearEntity~
    Svc->>Svc: Iterate & set isCurrent = false for all years
    Svc->>Repo: saveAll(previousYears)
    Svc->>Svc: Set target year isCurrent = true, status = ACTIVE
    Svc->>Repo: save(targetYear)
    Repo-->>Svc: Saved AcademicYearEntity
    Svc-->>Ctrl: AcademicYearResponse
    Ctrl-->>Admin: 200 OK ApiResponse~AcademicYearResponse~
```

---

## 3. Holiday Validation Activity Diagram

```mermaid
stateDiagram-v2
    [*] --> ReceiveHolidayCreateRequest
    ReceiveHolidayCreateRequest --> CheckDuplicateDate
    CheckDuplicateDate --> DateExists: Yes
    CheckDuplicateDate --> ValidateDate: No
    DateExists --> ThrowBadRequestException: Duplicate Date Error
    ValidateDate --> PersistHoliday
    PersistHoliday --> ReturnSuccessResponse
    ThrowBadRequestException --> [*]
    ReturnSuccessResponse --> [*]
```

---

## 4. Admin REST API Endpoint Catalog

| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/admin/dashboard` | `GET` | Super Admin, College Admin | Central dashboard statistics |
| `/api/v1/admin/health` | `GET` | Super Admin, College Admin | System health & resource telemetry |
| `/api/v1/admin/institution` | `GET / PUT` | Super Admin, College Admin | Institution profile & settings |
| `/api/v1/admin/academic-years` | `POST / GET` | Super Admin, College Admin | Academic year management |
| `/api/v1/admin/academic-years/{id}/set-current` | `POST` | Super Admin, College Admin | Set current active academic year |
| `/api/v1/admin/working-days` | `GET / PUT` | Super Admin, College Admin | Working days & timing config |
| `/api/v1/admin/holidays` | `POST / GET` | Super Admin, College Admin | Holiday calendar CRUD |
| `/api/v1/admin/settings` | `GET / PUT` | Super Admin, College Admin | System key-value settings |
| `/api/v1/admin/audit-logs/login-history` | `GET` | Super Admin, College Admin | Audit & login history inspection |
| `/api/v1/admin/files/upload` | `POST` | Super Admin, College Admin | Upload logo & documents |
| `/api/v1/admin/search` | `GET` | Super Admin, College Admin | Global multi-entity search |
