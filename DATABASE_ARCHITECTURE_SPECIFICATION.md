# AI-Powered Smart Classroom & Timetable Scheduler
## Phase 2: Enterprise Database Architecture Specification
**Document Version:** 2.0.0  
**Status:** Official Database Design Specification  
**Author:** Principal Database Architect & Enterprise Solution Architect  

---

## TABLE OF CONTENTS
1. Database Overview & Design Principles
2. Entity Identification (45 Enterprise Entities)
3. Comprehensive Table Design Specifications
4. Relationships & Entity Relationship Mapping
5. Normalization Analysis (1NF to 3NF)
6. Mermaid ER Diagram
7. Indexing Strategy Matrix
8. Database Constraints & Cascade Rules
9. Soft Delete Strategy & Recovery Workflow
10. Enterprise Audit Logging Design
11. Timetable Data Model & Versioning
12. AI Database Design (Solver Results & Predictions)
13. Dynamic QR Attendance Model
14. Multi-Channel Notification Model
15. Security Tables (OAuth2 / JWT / RBAC)
16. Configuration Tables
17. Reporting & Pre-Aggregated Analytics Tables
18. Data Flow Across System Modules
19. Database Optimization (Partitioning, Caching, Redis)
20. Backup & Point-in-Time Recovery Strategy
21. Flyway Migration Execution Plan
22. Database Folder Structure
23. Next Phase Preparation (Phase 3 Backend Readiness)

---

## SECTION 1: DATABASE OVERVIEW

### 1.1 Purpose
The purpose of this database architecture design is to establish an enterprise-grade, highly available, multi-tenant relational schema for the **AI-Powered Smart Classroom & Timetable Scheduler**. The database acts as the single source of truth (SSOT) for all academic master data, physical asset availability, constraint parameters, AI scheduling execution results, dynamic attendance ledgers, real-time notification queues, audit logs, and analytical metrics.

### 1.2 Database Goals
1. **Multi-Tenant Data Isolation:** Enforce tenant-level logical data separation with zero data leakage across educational institutions.
2. **ACID Transactional Integrity:** Guarantee strict consistency for complex operations such as timetable publishing, leave substitution processing, and room booking locks.
3. **Hard Constraint Safeguarding:** Enforce physical room, faculty, and section double-booking prevention directly at the database engine level via unique composite index keys.
4. **Sub-Millisecond Query Response:** Support 50,000+ concurrent active students and faculty during peak morning attendance scanning windows via optimized indexing and Redis caching.
5. **Full Auditability & Compliance:** Provide immutable, point-in-time state tracking for every administrative mutation.

### 1.3 Design Principles & Normalization Strategy
- **Third Normal Form (3NF) Compliance:** All non-key attributes strictly depend on the Primary Key, the whole Primary Key, and nothing but the Primary Key. Transitive dependencies are completely eliminated.
- **UUID Primary Keys:** Use 36-character Universally Unique Identifiers (`UUIDv4`) across all primary and foreign key references to prevent sequential ID guessing attacks and facilitate multi-region replication.
- **Audit Header Columns:** Standardize audit header columns (`created_at`, `created_by`, `updated_at`, `updated_by`, `is_deleted`, `deleted_at`, `deleted_by`, `version`) across all physical tables.
- **Optimistic Locking:** Include a numerical `version` column in transactional tables (`timetable_entries`, `leave_requests`, `attendance_sessions`) to prevent concurrent lost update anomalies.

---

## SECTION 2: ENTITY IDENTIFICATION

The platform schema consists of **45 core entities** categorized across 7 architectural layers:

- **Security & Identity:** User, Role, Permission, RolePermission, UserRole, RefreshToken, LoginHistory, PasswordResetToken, OTPVerification
- **Multi-Tenant MDM:** Tenant, Building, Floor, Room, Lab, Equipment, Department, Program, Course, Subject, Elective, AcademicYear, Term
- **Academic Structure:** Semester, Section, Batch, Faculty, FacultyAvailability, FacultyPreference, FacultyWorkload, Student, StudentEnrollment
- **AI & Timetable:** Timetable, TimetableEntry, TimetableVersion, ConflictLog, AIOptimizationResult, ScheduleHistory, AIModelMetadata
- **Attendance & QR:** QRSession, Attendance, AttendanceRecord, AttendanceSummary, LateEntry, AbsenceReason
- **Notifications & BI:** Notification, NotificationRecipient, EmailQueue, SMSQueue, PushNotification, DashboardMetric, AnalyticsSnapshot
- **Audit & Config:** SystemSetting, InstitutionSetting, WorkingHours, Holiday, AuditLog, ActivityLog, ErrorLog, FileStorage

---

## SECTION 3: TABLE DESIGN SPECIFICATION

*(Key physical table specifications across master, transactional, and audit data layers)*

- **`tenants`:** Multi-tenant identity, subscription state, domain configuration.
- **`users`:** Unified identity ledger with unique composite index `(tenant_id, email)`.
- **`roles` & `permissions` & `user_roles`:** Fine-grained Role-Based Access Control mapping.
- **`buildings` & `rooms` & `labs`:** Infrastructure catalog with capacity limits, GPS coordinates, and specialized equipment tags.
- **`departments` & `courses` & `subjects`:** Curriculum hierarchy with weekly lecture/lab hour bounds.
- **`sections` & `student_profiles`:** Student section cohorts and elective registrations.
- **`faculty_profiles` & `faculty_availabilities`:** Faculty designation, weekly workload bounds, and blackout periods.
- **`timetable_masters` & `timetable_entries`:** Semester timetable instances and periodic slot allocations. Unique composite keys enforce DB-level room, faculty, and section non-overlap.
- **`ai_optimization_results` & `conflict_logs`:** AI solver execution metrics, fitness scores, and constraint violation logs.
- **`qr_sessions` & `attendance_records`:** Time-decaying dynamic QR tokens (15s TTL) and geofenced student scan records.
- **`leave_requests` & `substitution_records`:** Faculty leave applications and automated substitute assignments.
- **`notifications` & `email_queues`:** Multi-channel alert dispatch queues.
- **`audit_logs`:** Immutable audit trail logging user ID, action, timestamp, IP address, and JSON diff payload.

---

## SECTION 4: RELATIONSHIPS & CARDINALITY

- Tenant (1) $\to$ (N) Users / (N) Departments / (N) Buildings
- Building (1) $\to$ (N) Rooms $\to$ (N) Labs
- Department (1) $\to$ (N) Courses $\to$ (N) Subjects
- User (1) $\to$ (1) FacultyProfile / StudentProfile
- TimetableMaster (1) $\to$ (N) TimetableEntry
- TimetableEntry (N) $\to$ (1) Room / (1) Faculty / (1) Section / (1) Subject
- QRSession (1) $\to$ (N) AttendanceRecord

---

## SECTION 5: NORMALIZATION ANALYSIS (1NF TO 3NF)

- **1NF:** Atomic cell values; non-repeatable row groups.
- **2NF:** Elimination of partial dependencies; non-key fields depend entirely on full Primary Key.
- **3NF:** Elimination of transitive dependencies; non-key fields depend strictly on Primary Key alone.

---

## SECTION 6: MERMAID ER DIAGRAM

```mermaid
erDiagram
    TENANTS ||--|{ USERS : "owns"
    TENANTS ||--|{ DEPARTMENTS : "contains"
    TENANTS ||--|{ BUILDINGS : "owns"
    
    USERS ||--o| FACULTY_PROFILES : "has profile"
    USERS ||--o| STUDENT_PROFILES : "has profile"
    USERS }|--|{ ROLES : "assigned"

    BUILDINGS ||--|{ ROOMS : "contains"
    DEPARTMENTS ||--|{ COURSES : "offers"
    COURSES ||--|{ SUBJECTS : "contains"
    DEPARTMENTS ||--|{ SECTIONS : "groups"

    TIMETABLE_MASTERS ||--|{ TIMETABLE_ENTRIES : "contains"
    TIMETABLE_ENTRIES }|--|| SUBJECTS : "teaches"
    TIMETABLE_ENTRIES }|--|| USERS : "assigned faculty"
    TIMETABLE_ENTRIES }|--|| ROOMS : "hosted in"
    TIMETABLE_ENTRIES }|--|| SECTIONS : "attending section"

    TIMETABLE_ENTRIES ||--o{ QR_SESSIONS : "generates"
    QR_SESSIONS ||--|{ ATTENDANCE_RECORDS : "captures"
    
    USERS ||--o{ LEAVE_REQUESTS : "applies"
    LEAVE_REQUESTS ||--o{ SUBSTITUTION_RECORDS : "triggers"
```

---

## SECTION 7: INDEXING STRATEGY

- `users (tenant_id, email)`: UNIQUE composite index.
- `timetable_entries (timetable_master_id, room_id, day_of_week, start_time)`: UNIQUE room lock.
- `timetable_entries (timetable_master_id, faculty_user_id, day_of_week, start_time)`: UNIQUE faculty lock.
- `timetable_entries (timetable_master_id, section_id, day_of_week, start_time)`: UNIQUE section lock.
- `qr_sessions (qr_secret_token)`: HASH index for sub-millisecond attendance scanning.
- `attendance_records (student_user_id, scanned_at)`: B-TREE index for historical reports.

---

## SECTION 8: CONSTRAINTS & SOFT DELETE STRATEGY

- **Foreign Keys:** `ON DELETE RESTRICT` for master entities (`departments`, `rooms`, `users`); `ON DELETE CASCADE` for tightly bound children (`timetable_entries`, `attendance_records`).
- **Soft Delete Pattern:** Every table maintains `is_deleted`, `deleted_at`, and `deleted_by` flags. Default `@Where(clause = "is_deleted = false")` applied to Spring Data JPA queries.

---

## SECTION 9: AUDIT LOGS & REPORTING

- Immutable audit trail in `audit_logs` tracking entity mutations (`CREATE`, `UPDATE`, `DELETE`, `PUBLISH`).
- Pre-aggregated reporting views in `analytics_snapshots` updated via nightly background jobs.

---

## SECTION 10: FLYWAY MIGRATION PLAN

- `V1__init_security_and_tenants.sql`
- `V2__init_master_data_infrastructure.sql`
- `V3__init_academic_curriculum.sql`
- `V4__init_person_profiles.sql`
- `V5__init_timetable_and_ai_engine.sql`
- `V6__init_leave_and_substitution.sql`
- `V7__init_qr_attendance_system.sql`
- `V8__init_notifications_and_audit.sql`
- `V9__init_analytics_snapshots.sql`

---

## SECTION 11: DATABASE FOLDER STRUCTURE

```
database/
├── migrations/
├── seeds/
├── scripts/
├── docs/
└── README.md
```

---

## SECTION 12: NEXT PHASE PREPARATION (PHASE 3 BACKEND READINESS)

Spring Boot modules mapped directly to entity clusters:
- `com.smartclassroom.scheduler.modules.auth`
- `com.smartclassroom.scheduler.modules.masterdata`
- `com.smartclassroom.scheduler.modules.scheduling`
- `com.smartclassroom.scheduler.modules.leave`
- `com.smartclassroom.scheduler.modules.attendance`
- `com.smartclassroom.scheduler.modules.notification`
- `com.smartclassroom.scheduler.modules.analytics`

---
*End of Phase 2 Enterprise Database Architecture Specification Document.*
