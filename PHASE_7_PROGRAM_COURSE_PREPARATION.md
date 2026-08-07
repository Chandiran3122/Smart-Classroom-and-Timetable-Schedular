# Phase 7 Preparation Specification: Program & Course Management

## Overview
This document specifies the design blueprint and required class inventory for **Phase 7: Program & Course Management**. The Program & Course Management module bridges academic departments to degree offerings and course curriculums.

> [!NOTE]
> This specification details the structural design for Phase 7. No classes defined in this document are implemented in Phase 6.

---

## 1. Entities Inventory (`com.smartclassroom.scheduler.modules.programcourse.entity`)
1. `DegreeProgramEntity`: Represents academic degree programs (e.g. B.Tech Computer Science, M.Tech Data Science).
2. `ProgramLevel`: Enum (`UNDERGRADUATE`, `POSTGRADUATE`, `DOCTORAL`, `DIPLOMA`).
3. `CourseEntity`: Represents courses offered within degree programs (e.g., CS101 - Data Structures).
4. `CourseType`: Enum (`THEORY`, `PRACTICAL`, `INTEGRATED`, `SEMINAR`).
5. `CurriculumMappingEntity`: Maps courses to degree programs, semester tracks, and credit requirements.

---

## 2. Repositories Inventory (`com.smartclassroom.scheduler.modules.programcourse.repository`)
1. `DegreeProgramRepository`: Access methods for degree programs.
2. `CourseRepository`: Access methods for courses.
3. `CurriculumMappingRepository`: Access methods for curriculum mapping.

---

## 3. Services Inventory (`com.smartclassroom.scheduler.modules.programcourse.service`)
1. `DegreeProgramService` / `DegreeProgramServiceImpl`: CRUD and accreditation management for degree tracks.
2. `CourseService` / `CourseServiceImpl`: Course definition, credit calculation, and prerequisites.
3. `CurriculumService` / `CurriculumServiceImpl`: Managing degree program curriculums across semester tracks.

---

## 4. DTOs Inventory (`com.smartclassroom.scheduler.modules.programcourse.dto`)
- Degree Program: `ProgramCreateRequest`, `ProgramUpdateRequest`, `ProgramResponse`, `ProgramSearchRequest`.
- Course: `CourseCreateRequest`, `CourseUpdateRequest`, `CourseResponse`, `CourseSearchRequest`.
- Curriculum: `CurriculumMappingRequest`, `CurriculumMappingResponse`.

---

## 5. REST Controllers Inventory (`com.smartclassroom.scheduler.modules.programcourse.controller`)
1. `DegreeProgramController` (`/api/v1/programs`)
2. `CourseController` (`/api/v1/courses`)
3. `CurriculumController` (`/api/v1/curriculums`)

---

## 6. Key Business Rules for Phase 7
- **BR-PROG-01**: Program codes must be unique across the tenant.
- **BR-PROG-02**: A program cannot be deleted if active student batches or courses are enrolled.
- **BR-COURSE-01**: Total course credits must equal the sum of lecture hours, tutorial hours, and practical lab hours according to AICTE/UGC credit standards.
- **BR-COURSE-02**: Prerequisites must be validated to prevent cyclical dependency loops.
