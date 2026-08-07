# Phase 10 Preparation Specification: Faculty & Workload Management

## Overview
This document specifies the design blueprint, class inventory, data structures, and business rules for **Phase 10: Enterprise Faculty & Workload Management**. This module will handle faculty profile cataloging, academic qualifications, teaching preferences, skill tags, maximum weekly workload limits, and real-time availability matrices for AI timetable generation.

> [!NOTE]
> This specification details the structural design for Phase 10. No classes defined in this document are implemented in Phase 9.

---

## 1. Planned Entities Inventory (`com.smartclassroom.scheduler.modules.faculty.entity`)
1. `FacultyEntity`: Primary faculty profile (designation, employee ID, department, employment status, max weekly teaching hours limit).
2. `FacultyQualificationEntity`: Academic degrees, specializations, research focus areas, and institutional certifications.
3. `FacultySkillEntity`: Subject domain expertise tags, laboratory instrument competencies, and course teaching eligibility.
4. `FacultyPreferenceEntity`: Preferred teaching time slots, preferred days, preferred lecture halls, and shift constraints.
5. `FacultyAvailabilityEntity`: Real-time availability grid, approved leave locks, administrative duty blocks, and time-off windows.
6. `FacultyWorkloadEntity`: Active semester teaching load tracking (assigned lecture hours, lab hours, tutorial hours, administrative overload).

---

## 2. Planned Repositories Inventory (`com.smartclassroom.scheduler.modules.faculty.repository`)
1. `FacultyRepository`: Core access methods for faculty profiles.
2. `FacultyQualificationRepository`: Access methods for academic qualifications.
3. `FacultySkillRepository`: Access methods for subject expertise tags.
4. `FacultyPreferenceRepository`: Access methods for time and location preferences.
5. `FacultyAvailabilityRepository`: Access methods for availability matrices and leave locks.
6. `FacultyWorkloadRepository`: Access methods for workload computations.

---

## 3. Planned Services Inventory (`com.smartclassroom.scheduler.modules.faculty.service`)
1. `FacultyService` / `FacultyServiceImpl`: Profile management, onboarding, designation tracking, soft-deletion.
2. `FacultySkillService` / `FacultySkillServiceImpl`: Expertise mapping, subject allocation eligibility checks.
3. `FacultyAvailabilityService` / `FacultyAvailabilityServiceImpl`: Availability matrix computation, leave locking, schedule lock verification.
4. `FacultyWorkloadService` / `FacultyWorkloadServiceImpl`: Weekly workload calculations, overload detection, balanced distribution metrics.

---

## 4. Planned DTOs Inventory (`com.smartclassroom.scheduler.modules.faculty.dto`)
- Faculty: `FacultyCreateRequest`, `FacultyUpdateRequest`, `FacultyResponse`, `FacultySummaryDto`, `FacultySearchRequest`.
- Skill: `FacultySkillRequest`, `FacultySkillResponse`.
- Preference: `FacultyPreferenceRequest`, `FacultyPreferenceResponse`.
- Availability: `FacultyAvailabilityRequest`, `FacultyAvailabilityResponse`, `FacultyLeaveLockRequest`.
- Workload: `FacultyWorkloadResponse`, `FacultyWorkloadSummaryDto`.

---

## 5. Planned REST Controllers Inventory (`com.smartclassroom.scheduler.modules.faculty.controller`)
1. `FacultyController` (`/api/v1/faculty`)
2. `FacultySkillController` (`/api/v1/faculty/skills`)
3. `FacultyPreferenceController` (`/api/v1/faculty/preferences`)
4. `FacultyAvailabilityController` (`/api/v1/faculty/availability`)
5. `FacultyWorkloadController` (`/api/v1/faculty/workload`)

---

## 6. Key Business Rules for Phase 10
- **BR-FAC-01**: Employee ID must be unique across the tenant institution.
- **BR-FAC-02**: A faculty member's total assigned weekly teaching hours cannot exceed their configured `maxWeeklyHours` limit (e.g. 16 hours/week for Professors, 20 hours/week for Assistant Professors).
- **BR-FAC-03**: Faculty members cannot be assigned to teach subjects outside their verified `FacultySkill` domain eligibility tags.
- **BR-FAC-04**: Leave locks and administrative blocks statically override all scheduling availability windows.
