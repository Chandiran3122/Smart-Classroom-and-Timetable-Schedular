# Phase 8 Preparation Specification: Semester, Section & Batch Management

## Overview
This document specifies the design blueprint and required class inventory for **Phase 8: Semester, Section & Batch Management**. This module connects programs and courses to active student cohorts, semester terms, and section assignments.

> [!NOTE]
> This specification details the structural design for Phase 8. No classes defined in this document are implemented in Phase 7.

---

## 1. Entities Inventory (`com.smartclassroom.scheduler.modules.structure.entity`)
1. `SemesterEntity`: Represents academic semesters (e.g. Semester 1 through Semester 8).
2. `SectionEntity`: Represents student cohort divisions (e.g., Section A, Section B).
3. `BatchEntity`: Academic student batch track (e.g., Batch 2026-2030).
4. `AcademicTermEntity`: Academic session term (e.g., Odd Semester 2026-2027, Even Semester 2026-2027).

---

## 2. Repositories Inventory (`com.smartclassroom.scheduler.modules.structure.repository`)
1. `SemesterRepository`: Access methods for semesters.
2. `SectionRepository`: Access methods for student sections.
3. `BatchRepository`: Access methods for student batches.
4. `AcademicTermRepository`: Access methods for academic terms.

---

## 3. Services Inventory (`com.smartclassroom.scheduler.modules.structure.service`)
1. `SemesterService` / `SemesterServiceImpl`: Semester term setup and credit bounds.
2. `SectionService` / `SectionServiceImpl`: Section capacity management and student grouping.
3. `BatchService` / `BatchServiceImpl`: Student intake batch management.
4. `AcademicTermService` / `AcademicTermServiceImpl`: Term schedule configuration.

---

## 4. DTOs Inventory (`com.smartclassroom.scheduler.modules.structure.dto`)
- Semester: `SemesterCreateRequest`, `SemesterResponse`.
- Section: `SectionCreateRequest`, `SectionResponse`.
- Batch: `BatchCreateRequest`, `BatchResponse`.
- Academic Term: `AcademicTermCreateRequest`, `AcademicTermResponse`.

---

## 5. REST Controllers Inventory (`com.smartclassroom.scheduler.modules.structure.controller`)
1. `SemesterController` (`/api/v1/semesters`)
2. `SectionController` (`/api/v1/sections`)
3. `BatchController` (`/api/v1/batches`)
4. `AcademicTermController` (`/api/v1/academic-terms`)

---

## 6. Key Business Rules for Phase 8
- **BR-SEM-01**: A Semester must belong to a valid degree program.
- **BR-SEC-01**: Student count per section cannot exceed maximum room capacity configured for assigned lecture halls.
- **BR-BATCH-01**: Batch years must be within valid institutional operating windows.
