# Phase 5 Preparation Specification: Enterprise Admin Module

## Overview
This document specifies the architectural blueprint and component inventory for **Phase 5: Enterprise Admin Module**. The Admin Module provides tenant management, institutional structure management (departments, buildings, rooms, equipment), global system settings, and administrative audit inspection.

---

## 1. Planned Entities
1. `TenantConfigEntity`: Tenant-specific operational policies (working days, period durations, default room padding).
2. `SystemAuditLogEntity`: System-wide immutable administrative audit ledger.
3. `SystemSettingEntity`: Global key-value system configuration properties.

## 2. Planned Repositories
1. `TenantConfigRepository`: Interface for accessing `TenantConfigEntity`.
2. `SystemAuditLogRepository`: Interface for paginated audit log queries.
3. `SystemSettingRepository`: Interface for tenant setting lookup.

## 3. Planned Services & Interfaces
1. `TenantAdminService` / `TenantAdminServiceImpl`: Tenant onboarding, suspension, quota management.
2. `InstitutionalDataService` / `InstitutionalDataServiceImpl`: Bulk management of campus infrastructure.
3. `AdminAuditService` / `AdminAuditServiceImpl`: Querying system logs and security audit trails.
4. `SystemSettingsService` / `SystemSettingsServiceImpl`: Managing dynamic institutional rules.

## 4. Planned REST Controllers
1. `TenantAdminController` (`/api/v1/admin/tenants`): Super Admin tenant management endpoints.
2. `InstitutionalAdminController` (`/api/v1/admin/institution`): Department, building, and room administration.
3. `AdminAuditController` (`/api/v1/admin/audit-logs`): Audit trail inspection endpoints.
4. `SystemSettingsController` (`/api/v1/admin/settings`): Tenant setting management endpoints.

## 5. Planned DTOs & Mappers
- DTOs: `TenantCreateRequest`, `TenantResponse`, `TenantStatusUpdateRequest`, `DepartmentAdminRequest`, `RoomAdminRequest`, `AuditLogQueryRequest`, `AuditLogResponse`, `SystemSettingDto`.
- Mappers: `TenantAdminMapper`, `InstitutionalAdminMapper`, `SystemSettingMapper`.

## 6. Planned Business Rules & Validation
- **BR-ADM-01**: Only users with `ROLE_SUPER_ADMIN` can create or suspend institutional tenants.
- **BR-ADM-02**: Tenant codes must be globally unique alphanumeric strings (3-50 chars).
- **BR-ADM-03**: Soft deletion must be enforced for all department and room administrative resources to prevent cascading timetable deletion.
- **BR-ADM-04**: Immutable audit logging must capture all administrative privilege grants and setting alterations with IP address and timestamp.
