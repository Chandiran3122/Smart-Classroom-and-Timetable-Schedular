# Phase 11 Preparation Specification: Student Management

## Overview
This document specifies the design blueprint, data model inventory, enrollment constraints, and business rules for **Phase 11: Enterprise Student Management Module**. This module will catalog student academic profiles, program enrollments, section assignments, elective preferences, course registrations, and attendance track models.

> [!NOTE]
> This specification details the architectural blueprint for Phase 11. No classes defined in this document are implemented in Phase 10.

---

## 1. Planned Entities Inventory (`com.smartclassroom.scheduler.modules.student.entity`)
1. `StudentEntity`: Primary student profile (roll number, registration number, full name, email, phone, gender, date of birth, admission date, academic status).
2. `StudentEnrollmentEntity`: Program, semester, section, and batch enrollment records across academic years.
3. `StudentElectiveChoiceEntity`: Student elective subject selections mapped to curriculum elective groups with ranking priorities.
4. `StudentAcademicProfileEntity`: Cumulative GPA, earned credits, academic probation status, backlogs count, and graduation eligibility.
5. `StudentAttendanceSummaryEntity`: Aggregate course attendance percentages and medical leave records.

---

## 2. Planned Repositories Inventory (`com.smartclassroom.scheduler.modules.student.repository`)
1. `StudentRepository`: Core access methods for student profiles.
2. `StudentEnrollmentRepository`: Access methods for section/batch allocations.
3. `StudentElectiveChoiceRepository`: Access methods for elective choices.
4. `StudentAcademicProfileRepository`: Access methods for GPA and credit tracking.
5. `StudentAttendanceSummaryRepository`: Access methods for attendance summaries.

---

## 3. Planned Services Inventory (`com.smartclassroom.scheduler.modules.student.service`)
1. `StudentService` / `StudentServiceImpl`: Student onboarding, profile management, status transitions.
2. `StudentEnrollmentService` / `StudentEnrollmentServiceImpl`: Batch/section allocation, semester promotion rules.
3. `StudentElectiveService` / `StudentElectiveServiceImpl`: Elective bidding, selection limits, prerequisite validation before enrollment.
4. `StudentAcademicProfileService` / `StudentAcademicProfileServiceImpl`: GPA calculations, credit auditing.

---

## 4. Planned DTOs Inventory (`com.smartclassroom.scheduler.modules.student.dto`)
- Student: `StudentCreateRequest`, `StudentUpdateRequest`, `StudentResponse`, `StudentSummaryDto`, `StudentSearchRequest`.
- Enrollment: `StudentEnrollmentRequest`, `StudentEnrollmentResponse`, `BatchAllocationRequest`.
- Elective Choice: `ElectiveSubmissionRequest`, `ElectiveChoiceResponse`.
- Academic Profile: `StudentAcademicProfileResponse`.

---

## 5. Planned REST Controllers Inventory (`com.smartclassroom.scheduler.modules.student.controller`)
1. `StudentController` (`/api/v1/students`)
2. `StudentEnrollmentController` (`/api/v1/students/enrollments`)
3. `StudentElectiveChoiceController` (`/api/v1/students/electives`)
4. `StudentAcademicProfileController` (`/api/v1/students/academic-profile`)

---

## 6. Key Business Rules & Enrollment Rules
- **BR-STU-01**: Student Roll Number and Registration Number must be unique across the institutional tenant.
- **BR-STU-02**: A student cannot be enrolled in a section that has reached its configured `maxCapacity`.
- **BR-STU-03**: Students cannot register for an elective subject unless all mandatory prerequisite subjects have been completed with passing grades.
- **BR-STU-04**: Elective selections must strictly satisfy the elective group's `minimumSelection` and `maximumSelection` bounds.
