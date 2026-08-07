# Enterprise Department Management Architecture Specification

## Overview
This document specifies the software architecture, class relationships, sequence diagrams, state transitions, and API catalog for **Phase 6: Enterprise Department Management** of the **AI-Powered Smart Classroom & Timetable Scheduler**.

---

## 1. Class Diagram Architecture

```mermaid
classDiagram
    class DepartmentEntity {
        +String id
        +String tenantId
        +String code
        +String name
        +String shortName
        +String description
        +DepartmentType departmentType
        +String schoolName
        +String hodUserId
        +String contactEmail
        +String contactPhone
        +String officeLocation
        +DepartmentStatus status
        +Boolean isDeleted
        +LocalDateTime deletedAt
        +String deletedBy
        +String createdBy
        +String updatedBy
        +Long version
        +LocalDateTime createdAt
        +LocalDateTime updatedAt
    }

    class DepartmentType {
        <<enumeration>>
        ACADEMIC
        RESEARCH
        ADMINISTRATIVE
        SUPPORT
    }

    class DepartmentStatus {
        <<enumeration>>
        ACTIVE
        INACTIVE
        ARCHIVED
    }

    DepartmentEntity "1" -- "1" DepartmentType
    DepartmentEntity "1" -- "1" DepartmentStatus
```

---

## 2. Department Creation Sequence Diagram

```mermaid
sequenceDiagram
    autonumber
    actor Admin as College Admin / Super Admin
    participant Ctrl as DepartmentController
    participant Svc as DepartmentServiceImpl
    participant Repo as DepartmentRepository
    participant DB as MySQL Database

    Admin->>Ctrl: POST /api/v1/departments (DepartmentCreateRequest)
    Ctrl->>Svc: createDepartment(tenantId, currentUserId, request)
    Svc->>Repo: existsByTenantIdAndCodeAndIsDeletedFalse(tenantId, code)
    Repo-->>Svc: false
    Svc->>Repo: existsByTenantIdAndNameAndIsDeletedFalse(tenantId, name)
    Repo-->>Svc: false
    Svc->>Repo: save(DepartmentEntity)
    Repo-->>Svc: Saved DepartmentEntity
    Svc-->>Ctrl: DepartmentResponse
    Ctrl-->>Admin: 201 Created ApiResponse~DepartmentResponse~
```

---

## 3. Department Lifecycle & Status Activity Diagram

```mermaid
stateDiagram-v2
    [*] --> ACTIVE: Created
    ACTIVE --> INACTIVE: Deactivate
    INACTIVE --> ACTIVE: Activate
    ACTIVE --> ARCHIVED: Archive
    INACTIVE --> ARCHIVED: Archive
    ACTIVE --> SOFT_DELETED: Delete
    INACTIVE --> SOFT_DELETED: Delete
    SOFT_DELETED --> ACTIVE: Restore
```

---

## 4. Department REST API Endpoint Catalog

| Endpoint | Method | Role Allowed | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/departments` | `POST` | Super Admin, College Admin | Create a new department |
| `/api/v1/departments/{id}` | `PUT` | Super Admin, College Admin, HOD | Update department details |
| `/api/v1/departments/{id}` | `DELETE` | Super Admin, College Admin | Soft-delete a department |
| `/api/v1/departments/{id}/restore` | `POST` | Super Admin, College Admin | Restore a soft-deleted department |
| `/api/v1/departments/{id}/activate` | `POST` | Super Admin, College Admin | Activate department |
| `/api/v1/departments/{id}/deactivate` | `POST` | Super Admin, College Admin | Deactivate department |
| `/api/v1/departments/{id}/archive` | `POST` | Super Admin, College Admin | Archive department |
| `/api/v1/departments/{id}` | `GET` | Super Admin, College Admin, HOD | Get department by ID |
| `/api/v1/departments/code/{code}` | `GET` | Super Admin, College Admin, HOD | Get department by code |
| `/api/v1/departments` | `GET` | Super Admin, College Admin, HOD | List all departments |
| `/api/v1/departments/search` | `POST` | Super Admin, College Admin, HOD | Multi-criteria specification search |
