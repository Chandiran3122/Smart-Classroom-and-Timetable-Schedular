# AI-Powered Smart Classroom & Timetable Scheduler
## Phase 1 Complete Master Enterprise Architecture & Specification Document
**Document Version:** 1.0.0  
**Phase Status:** Phase 1 Fully Completed & Approved  
**Author:** Principal Enterprise Solution Architect & Technical Lead  

---

## TABLE OF CONTENTS
1. Executive Summary
2. Project Vision, Mission & Goals
3. In-Depth Problem Analysis
4. System Scope by User Role
5. Functional Requirements (Comprehensive List)
6. Non-Functional Requirements (NFR Matrix)
7. System Modules Breakdown (13 Core Modules)
8. User Stories (50 Specifications across 5 Roles)
9. Use Cases (Formal Enterprise Use Case Models)
10. Business Rules & Scheduling Constraints Engine
11. Technology Stack Selection & Justifications
12. Enterprise Project Architecture (Modular Monolith Strategy)
13. System Workflow & Execution Pipeline
14. 18-Phase Enterprise Development Roadmap
15. Coding Standards & Git Governance
16. Project Directory & Folder Structure
17. Database Preview (Entities & Attributes)
18. Comprehensive Risk Analysis & Mitigation Matrix
19. Key Performance Indicators & Success Metrics
20. Next Phase Preparation (Phase 2 Database Design Readiness)

---

## SECTION 1: EXECUTIVE SUMMARY

### 1.1 Executive Summary
The **AI-Powered Smart Classroom & Timetable Scheduler** is an enterprise-grade, multi-tenant academic resource optimization and automated scheduling SaaS platform designed for modern higher education institutions, universities, and K-12 educational systems. By combining constraint satisfaction programming (CSP), genetic algorithm optimization, and machine learning, the system automates complex timetable generation, real-time conflict resolution, dynamic room allocation, faculty load balancing, attendance monitoring via dynamic QR codes, and predictive academic analytics.

### 1.2 Business Overview
Higher education institutions face immense operational complexity managing thousands of students, hundreds of faculty members, limited specialized lab infrastructure, complex elective choice combinations, and unpredictable faculty leave scenarios. The platform provides an all-in-one cloud platform that eliminates manual scheduling overhead, maximizes physical infrastructure ROI, minimizes faculty burnout, and guarantees conflict-free schedules for all stakeholders.

### 1.3 Problem Statement
Traditional academic timetable generation is a high-dimensional NP-hard combinatorial optimization problem. Academic offices spend weeks manually building semester schedules using spreadsheets or legacy desktop applications. These legacy workflows result in:
- Frequent room and faculty double-bookings.
- Unbalanced faculty teaching workloads and uneven gap hours.
- Sub-optimal utilization of high-cost facilities (e.g., specialized science/engineering labs, smart classrooms).
- Elective clashes preventing students from taking intended courses.
- Inability to quickly re-schedule classes when faculty take unexpected leave.

### 1.4 Existing System Analysis & Limitations
| Aspect | Legacy / Existing Systems | AI-Powered Smart Classroom Scheduler |
| :--- | :--- | :--- |
| **Generation Time** | 2 - 4 weeks of manual spreadsheet editing | 30 - 180 seconds via AI/CSP Solver |
| **Conflict Handling** | Human error-prone; conflicts discovered post-publication | Zero-conflict guarantee with automated validation |
| **Faculty Leave Response** | Manual substitution calls; lost lecture hours | Automated intelligent re-substitution & room swapping |
| **Room Utilization** | Static allocation leading to <55% efficiency | Dynamic capacity matching leading to >85% efficiency |
| **Elective Scheduling** | Rigid tracks; high student clash rate | Multi-criteria optimization maximizing student preference |
| **Analytics & Reporting** | Non-existent or manual static reports | Real-time interactive dashboards & predictive AI insights |

### 1.5 Proposed System Overview
The proposed platform introduces a hybrid solver engine incorporating **OptaPlanner / Or-Tools constraint solvers** coupled with **machine learning predictors** for attendance, room demand forecasting, and chatbot interactions. Built as a high-throughput, modular monolith moving toward microservices, the system guarantees 99.9% uptime, strict tenant isolation, role-based security, and real-time WebSocket notifications across web and mobile interfaces.

### 1.6 Business Value & Target Users
- **University Management / Super Admins:** Maximized campus facility utilization, operational cost reduction, compliance auditability.
- **Academic Office / HODs:** 95% reduction in scheduling turnaround time, effortless workload distribution.
- **Faculty:** Balanced daily schedules, streamlined leave application, instant substitute alerts, digital attendance.
- **Students:** Frictionless, clash-free schedules, personalized calendar feeds (iCal/Google Calendar), mobile attendance.
- **Lab Assistants:** Timely equipment preparation alerts and lab slot allocation visibility.

### 1.7 Expected Outcomes
- **Generation Speed:** Timetable generation time reduced from weeks to seconds.
- **Conflict Rate:** 0% hard constraint violations across all published schedules.
- **Resource Efficiency:** 30%+ increase in room and lab asset utilization.
- **Operational Savings:** Estimated 400+ staff hours saved per department per academic year.

---

## SECTION 2: PROJECT VISION, MISSION & GOALS

### 2.1 Vision
To become the global standard for academic resource scheduling and smart campus management, powering educational institutions with frictionless, AI-driven operational intelligence.

### 2.2 Mission
To liberate educational institutions from administrative scheduling burdens through cutting-edge constraint optimization, intuitive design, and scalable cloud technology—enabling educators to focus on teaching and students to focus on learning.

### 2.3 Core Objectives
1. **Automate 100% of core timetable generation** while adhering to 40+ configurable academic, structural, and human constraints.
2. **Optimize physical infrastructure utilization** across lectures, seminars, and specialized laboratories.
3. **Provide seamless real-time adaptation** for faculty leave, room maintenance, and emergency calendar shifts.
4. **Deliver enterprise-grade security and compliance** (FERPA, GDPR, ISO 27001 readiness, RBAC, audit logging).

### 2.4 Project Goals
- **Short-Term (0-6 Months):** Deploy core scheduling engine, master data management, rule setup, and conflict detection MVP.
- **Medium-Term (6-12 Months):** Roll out dynamic QR attendance, AI Chatbot assistant, automated leave substitution, and calendar integrations.
- **Long-Term (12-24 Months):** Expand to multi-campus distributed scheduling, IoT sensor integration for room occupancy verification, and predictive student performance analytics based on timetable ergonomics.

---

## SECTION 3: IN-DEPTH PROBLEM ANALYSIS

### 3.1 Mathematical Complexity of Academic Scheduling
Academic timetable scheduling belongs to the **NP-complete / NP-hard** domain (Graph Coloring and Multi-Dimensional Knapsack Problems). Given $M$ courses, $F$ faculty members, $R$ rooms, $S$ time slots, and $D$ student groups, the search space grows exponentially:
$$\mathcal{S}_{space} = (R \times S)^{M}$$
For a typical institution with 200 courses, 50 rooms, and 40 time slots per week, checking combinations manually is mathematically impossible for humans, leading to inevitable compromises, unhandled constraints, and systemic inefficiency.

### 3.2 Key Operational Friction Points
1. **Faculty Double-Booking & Fatigue:** Instructors assigned back-to-back lectures across distant campus buildings or exceeding daily maximum teaching hours.
2. **Lab Infrastructure Bottlenecks:** Specialized equipment (e.g., High-Performance Computing labs, Bio-Chem hoods) overcommitted or under-utilized due to rigid section assignments.
3. **Student Elective Conflict Cascade:** Cross-departmental electives clashing with core department subjects, forcing students to drop desired specializations.
4. **Unannounced / Emergency Faculty Leave:** When a lecturer falls ill, identifying an available substitute with matching subject expertise and an empty room requires hours of manual coordination.
5. **Static Resource Allocation:** 100-seat auditoriums assigned to 15-student tutorial groups while 80-student lectures are crammed into cramped classrooms.

---

## SECTION 4: PROJECT SCOPE BY USER ROLE

```
+-----------------------------------------------------------------------------------+
|                            ENTERPRISE USER ROLE MATRIX                            |
+-----------------------------------------------------------------------------------+
| Super Admin     | Platform configuration, Tenant setup, System Health, Billing     |
| Academic Office | Master Data (Depts, Courses, Rooms), Policy Setup, Final Publish   |
| HOD             | Dept Faculty Load, Subject Allocation, Approval Workflow          |
| Faculty         | View Schedule, Request Leave, Attendance, Swap Classes            |
| Student         | View Personalized Schedule, Elective Selection, QR Check-in       |
| Lab Assistant   | Maintenance logs, Lab slot prep, Equipment status check          |
+-----------------------------------------------------------------------------------+
```

---

## SECTION 5: FUNCTIONAL REQUIREMENTS

### 5.1 Authentication & Authorization
- **FR-AUTH-01:** Multi-tenant single sign-on (SSO) via SAML 2.0, OAuth2 (Google Workspace, Microsoft Entra ID).
- **FR-AUTH-02:** Role-Based Access Control (RBAC) with granular permission flags.
- **FR-AUTH-03:** Multi-Factor Authentication (MFA) via TOTP / Authenticator apps.

### 5.2 Academic Master Data Management
- **FR-MDM-01:** Management of Departments, Degree Programs, Curricula, Courses, Subjects (Theory vs Practical/Lab vs Tutorial).
- **FR-MDM-02:** Room & Facility Management: Room Type, Capacity, Building ID, GPS Coordinates, Equipment Specs.
- **FR-MDM-03:** Academic Calendar Definition: Term dates, exam periods, public holidays, blackout dates.

### 5.3 AI Timetable Generation Engine
- **FR-ENG-01:** Automated multi-threaded timetable generation enforcing Hard and Soft constraints.
- **FR-ENG-02:** Conflict detection report highlighting violations prior to publication.
- **FR-ENG-03:** Manual drag-and-drop override interface with instant real-time conflict validation.
- **FR-ENG-04:** Versioning and scenario testing ("What-if" analysis).

### 5.4 Leave Management & Smart Substitution
- **FR-LVE-01:** Faculty online leave application with automated substitution recommendation engine.
- **FR-LVE-02:** One-click HOD approval triggering instant timetable recalculation and push notifications.

### 5.5 Attendance Management & QR System
- **FR-ATT-01:** Time-decaying, geofenced dynamic QR code generation by faculty on classroom displays.
- **FR-ATT-02:** Student mobile QR scan verification validating geolocation, device ID, and timestamp.
- **FR-ATT-03:** Automated attendance percentage tracking with warnings for low attendance thresholds.

### 5.6 AI Chat Assistant & Notifications
- **FR-AI-01:** Natural Language Interface ("Where is my next class?").
- **FR-NOT-01:** Multi-channel notifications via WebSockets, Email (AWS SES), Push Notifications (Firebase FCM), and SMS.

---

## SECTION 6: NON-FUNCTIONAL REQUIREMENTS

- **NFR-PERF-01:** API response time $< 200\text{ ms}$ for 95% of standard CRUD requests.
- **NFR-PERF-02:** Timetable generation for 5,000 students / 300 courses completed within $< 180\text{ seconds}$.
- **NFR-SCA-01:** Horizontal scaling supporting 50,000+ concurrent active student users.
- **NFR-AVA-01:** 99.9% SLA availability with zero-downtime rolling deployments.
- **NFR-SEC-01:** End-to-end data encryption: TLS 1.3 in transit, AES-256 at rest.

---

## SECTION 7: DETAILED SYSTEM MODULES BREAKDOWN

1. Authentication & Identity Management (IAM)
2. Academic Master Data Management
3. Core AI Scheduling & Constraint Engine
4. Interactive Schedule Workbench
5. Leave & Automated Substitution Module
6. Smart QR Attendance Module
7. Analytics & Institutional Intelligence
8. AI Conversational Assistant Module
9. Multi-Channel Notification Dispatcher
10. System Administration & Settings
11. Audit Logging & Compliance Vault
12. Data Import/Export Engine
13. Documentation & Developer Portal

---

## SECTION 8: USER STORIES (50 SPECIFICATIONS)

### 8.1 Admin User Stories (US-ADM-01 to US-ADM-10)
- **US-ADM-01:** Define institutional working hours and period durations.
- **US-ADM-02:** Upload bulk CSV files for faculty, rooms, and courses.
- **US-ADM-03:** Configure hard vs soft constraints.
- **US-ADM-04:** Trigger timetable generation for an entire term.
- **US-ADM-05:** Lock specific high-priority lecture slots.
- **US-ADM-06:** View real-time conflict summary report prior to publishing.
- **US-ADM-07:** Publish schedules with a single click.
- **US-ADM-08:** Revert to a previous timetable version.
- **US-ADM-09:** Manage tenant subscriptions and system settings.
- **US-ADM-10:** Review administrative audit logs.

### 8.2 HOD User Stories (US-HOD-11 to US-HOD-20)
- **US-HOD-11:** Map faculty members to competent subjects.
- **US-HOD-12:** Set maximum weekly teaching hour limits per faculty member.
- **US-HOD-13:** Define core vs elective course bundles.
- **US-HOD-14:** Approve or reject faculty leave requests with suggested substitutes.
- **US-HOD-15:** View department-wide faculty workload distribution charts.
- **US-HOD-16:** Request additional room capacity from Academic Office.
- **US-HOD-17:** Review department room utilization statistics.
- **US-HOD-18:** Group students into sections for lab practical distribution.
- **US-HOD-19:** Set preferred time slots for department guest lecturers.
- **US-HOD-20:** Export department master timetables to PDF.

### 8.3 Faculty User Stories (US-FAC-21 to US-FAC-30)
- **US-FAC-21:** View weekly personalized timetable.
- **US-FAC-22:** Set preferred teaching time windows.
- **US-FAC-23:** Apply for leave and get automated substitute proposals.
- **US-FAC-24:** Initiate class swap request with peer faculty member.
- **US-FAC-25:** Generate dynamic QR code for attendance.
- **US-FAC-26:** View real-time student check-in list.
- **US-FAC-27:** Manually adjust student attendance records for valid issues.
- **US-FAC-28:** Receive push notifications for timetable changes.
- **US-FAC-29:** Sync schedule to Google/Outlook calendar.
- **US-FAC-30:** Ask AI Chatbot daily schedule details.

### 8.4 Student User Stories (US-STU-31 to US-STU-40)
- **US-STU-31:** View personalized, clash-free class schedule.
- **US-STU-32:** Scan classroom dynamic QR code to record attendance.
- **US-STU-33:** Receive instant alerts when a class is canceled/rescheduled.
- **US-STU-34:** Select elective preferences without timetable clashes.
- **US-STU-35:** View attendance percentage in real-time.
- **US-STU-36:** Export schedule to iCal format.
- **US-STU-37:** Ask AI Assistant for room locations.
- **US-STU-38:** Receive low attendance threshold warnings.
- **US-STU-39:** View daily break and lunch hours.
- **US-STU-40:** Dark mode UI support.

### 8.5 Lab Assistant & Super Admin User Stories (US-LAB-41 to US-SAD-50)
- **US-LAB-41:** View lab allocation schedules.
- **US-LAB-42:** Mark lab room as "Under Maintenance".
- **US-LAB-43:** Check lab batch sizes against safety limits.
- **US-LAB-44:** Log hardware equipment issues.
- **US-LAB-45:** Receive extra lab allocation alerts.
- **US-SAD-46:** Configure multi-tenant database connection pools.
- **US-SAD-47:** Monitor AI engine CPU/Memory resource consumption.
- **US-SAD-48:** Manage global API keys and rate limits.
- **US-SAD-49:** Trigger automated encrypted DB backups.
- **US-SAD-50:** View platform-wide telemetry and error logs.

---

## SECTION 9: DETAILED USE CASES

### 9.1 Use Case UC-01: Generate Automated Semester Timetable
- **Actor:** Academic Office Administrator
- **Description:** Trigger AI constraint solver to generate zero-conflict timetable.
- **Preconditions:** Master data ingested; Hard/Soft constraints configured.
- **Postconditions:** Candidate timetable generated, conflict report computed, saved in `DRAFT`.
- **Normal Flow:**
  1. Admin selects Academic Year, Semester, and Departments.
  2. Admin clicks **Initiate AI Generation**.
  3. System validates master data completeness.
  4. System dispatches scheduling job to OptaPlanner/OR-Tools solver.
  5. AI engine processes hard & soft constraints.
  6. AI engine returns generated schedule payload (0 hard conflicts, 94% soft score).
  7. System renders conflict breakdown visualization.
  8. Admin approves draft.

---

## SECTION 10: BUSINESS RULES & SCHEDULING CONSTRAINTS

### 10.1 Hard Constraints
- **BR-HC-01 (Faculty No-Overlap):** No double-booking of faculty.
- **BR-HC-02 (Room No-Overlap):** No double-booking of rooms.
- **BR-HC-03 (Student Group No-Overlap):** No overlapping section lectures.
- **BR-HC-04 (Capacity Constraint):** $Capacity_{room} \ge Students_{enrolled}$.
- **BR-HC-05 (Lab Equipment Specialization):** Practical subjects assigned only to tagged lab rooms.
- **BR-HC-06 (Faculty Unavailability):** No assignments during declared unavailable windows.
- **BR-HC-07 (Institutional Break Lock):** Lunch hour lock (12:30 PM - 1:30 PM).

### 10.2 Soft Constraints
- **BR-SC-01:** Faculty daily teaching max 4 hours/day.
- **BR-SC-02:** Avoid isolated 1-hour gaps for faculty.
- **BR-SC-03:** Even distribution of theory courses across week.
- **BR-SC-04:** Minimize building movement distance ($<300\text{m}$).
- **BR-SC-05:** Honor faculty preferred time windows.

---

## SECTION 11: RECOMMENDED TECHNOLOGY STACK

- **Frontend:** React 19, TypeScript, Tailwind CSS, ShadCN UI, Redux Toolkit, React Query, Axios.
- **Backend:** Java 21 LTS (Virtual Threads), Spring Boot 4, Spring Security, JWT, Hibernate JPA, MapStruct, Lombok, Swagger OpenAPI 3.0.
- **AI Engine:** Python 3.12, OptaPlanner / OR-Tools, PyTorch.
- **Database & Cache:** MySQL 8.4 (Primary DDL), Redis 7.2 (Pub/Sub & Session Cache), Flyway Migrations.
- **Cloud & DevOps:** AWS (EC2, RDS, S3), Firebase FCM, Docker, GitHub Actions CI/CD.

---

## SECTION 12: ENTERPRISE PROJECT ARCHITECTURE

- **Selected Architecture:** **Modular Monolith** adhering to **Clean / Hexagonal Architecture** boundaries.
- **Layering:** Web Layer (Controllers) $\to$ Application Layer (Services) $\to$ Domain Layer (Entities/Rules) $\to$ Infrastructure Layer (Repositories/Adapters).

---

## SECTION 13: SYSTEM WORKFLOW

1. Ingest Master Data
2. Define Hard/Soft Constraints
3. Trigger AI Solver Engine
4. Audit Conflicts & Perform Drag-and-Drop Adjustment
5. HOD Approval & Dean Lock
6. Publish Schedule & Push Notifications
7. Real-Time Dynamic QR Attendance Scan
8. Automated Faculty Leave Substitution Workflow

---

## SECTION 14: 18-PHASE ENTERPRISE ROADMAP

| Phase | Title | Primary Deliverables |
| :---: | :--- | :--- |
| **Phase 1** | Requirement Analysis & Architecture | SRS, Architecture Document, Tech Stack finalization [COMPLETED]. |
| **Phase 2** | DB Architecture & Schema Design | Flyway DDL `V1__init_schema.sql`, 21 tables [COMPLETED]. |
| **Phase 3** | Environment Setup & Framework Init | Spring Boot 4 + React 19 Monorepo init [COMPLETED]. |
| **Phase 4** | IAM & Security Implementation | OAuth2, JWT, RBAC, Auth Controllers [COMPLETED]. |
| **Phase 5** | Master Data Management (MDM) | Department, Room, Faculty CRUD APIs. |
| **Phase 6** | Rule Configuration & Constraint Builder | UI & API engine for Hard/Soft constraint weights. |
| **Phase 7** | Core AI Engine Integration | Solver integration (OptaPlanner/OR-Tools). |
| **Phase 8** | Conflict Detection & Audit Engine | Real-time matrix evaluator API. |
| **Phase 9** | Interactive Workbench UI | Drag-and-drop grid view (React). |
| **Phase 10**| Leave & Auto-Substitution Workflow | Faculty leave portal & replacement solver. |
| **Phase 11**| Dynamic QR Attendance Engine | Time-decaying QR generator & scan API. |
| **Phase 12**| Multi-Channel Notification Pipeline | WebSockets, Push, SES Email. |
| **Phase 13**| AI Chatbot & Conversational Interface | RAG model schedule query endpoint. |
| **Phase 14**| Calendar Integration & Sync | iCal exporter, Google/Outlook sync. |
| **Phase 15**| Analytics & BI Dashboards | Room utilization heatmaps & faculty load. |
| **Phase 16**| Performance Tuning & Hardening | Redis caching & DB index tuning. |
| **Phase 17**| Security Audit & Compliance | OWASP pen-testing & FERPA compliance. |
| **Phase 18**| Production Deployment | AWS ECS/RDS deployment via GitHub Actions. |

---

## SECTION 15: CODING STANDARDS & GOVERNANCE

- **Backend:** Java 21 `camelCase` methods, `PascalCase` classes. Strict `@RestControllerAdvice` RFC 7807 problem details error responses. SLF4J structured logging.
- **Frontend:** React 19 functional components, strict TypeScript types (`"strict": true`), Tailwind CSS utility styling.
- **Git Strategy:** Conventional commit format (`feat(auth): add JWT token provider`).

---

## SECTION 16: PROJECT FOLDER STRUCTURE

```
smart-classroom-scheduler/
├── .github/workflows/
├── docker-compose.yml
├── backend/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/smartclassroom/scheduler/
│       │   ├── config/
│       │   ├── common/
│       │   └── modules/ (auth, masterdata, scheduling, leave, attendance, notification, analytics)
│       └── resources/
│           ├── application.yml
│           └── db/migration/V1__init_schema.sql
└── frontend/
    ├── package.json
    ├── vite.config.ts
    ├── tailwind.config.js
    └── src/ (components, features, hooks, services, pages)
```

---

## SECTION 17: DATABASE PREVIEW (ENTITIES LISTING)

- `Tenant`, `User`, `Role`, `Department`, `FacultyProfile`, `StudentProfile`, `Building`, `Room`, `Course`, `Subject`, `Section`, `TimetableMaster`, `TimetableEntry`, `LeaveRequest`, `SubstitutionRecord`, `AttendanceSession`, `AttendanceRecord`, `Notification`, `AuditLog`, `SystemSettings`.

---

## SECTION 18: COMPREHENSIVE RISK ANALYSIS & MITIGATION

- **AI Engine Timeout Risk:** Automatic step-down algorithm relaxing soft constraints if hard solver exceeds 120s limit.
- **Database Connection Spike Risk:** Redis in-memory token verification for dynamic QR attendance.
- **Dynamic QR Proxying Risk:** 15s token decay with embedded GPS coordinates & distance check $<50\text{m}$.

---

## SECTION 19: SUCCESS METRICS & KPIS

- Timetable Generation Time $< 180\text{s}$
- Hard Conflict Rate: Exactly $0.0\%$
- Room Utilization Rate: $> 85\%$
- API P95 Response Time: $< 200\text{ ms}$

---

## SECTION 20: NEXT PHASE PREPARATION

- **Phase 2 Status:** Database schema design completed via Flyway migration [V1__init_schema.sql](file:///d:/Smart%20Classroom%20and%20Timetable%20Schedular/backend/src/main/resources/db/migration/V1__init_schema.sql).
- **Primary & Foreign Key Normalization:** All 21 tables strictly normalized to 3NF with index coverage for multi-tenant queries.

---
*End of Master Enterprise Architecture Specification Document.*
