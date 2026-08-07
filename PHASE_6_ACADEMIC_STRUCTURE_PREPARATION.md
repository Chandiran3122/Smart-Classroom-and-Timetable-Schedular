# Phase 6 Preparation Specification: Academic Structure Module

## Overview
This document specifies the design blueprint and required class inventory for **Phase 6: Academic Structure Module**. The Academic Structure Module establishes the core educational hierarchy of the platform: Departments, Degree Programs, Courses, Semesters, Sections, Batches, Subjects, Electives, and Curriculums.

> [!NOTE]
> This specification details the structural design for Phase 6. No classes defined in this document are implemented in Phase 5.

---

## 1. Entities Inventory (`com.smartclassroom.scheduler.modules.academic.entity`)
1. `DepartmentEntity`: Represents academic departments (e.g. Computer Science, Mechanical Engineering).
2. `DegreeProgramEntity`: Degree programs offered by departments (e.g., B.Tech Computer Science, M.Tech Data Science).
3. `BatchEntity`: Academic student batch year (e.g. Batch 2026-2030).
4. `CourseEntity`: Curriculum course offerings (e.g., CS101, EC202).
5. `SemesterEntity`: Term semesters within degree programs (e.g. Semester 1 through 8).
6. `SectionEntity`: Student division cohorts (e.g. Section A, Section B).
7. `SubjectEntity`: Academic learning unit (Theory, Practical/Lab, Tutorial).
8. `ElectiveGroupEntity`: Grouping of elective choices for student selection.
9. `CurriculumEntity`: Master curriculum mapping connecting subjects, credits, and semesters.

---

## 2. Repositories Inventory (`com.smartclassroom.scheduler.modules.academic.repository`)
1. `DepartmentRepository`: Access methods for departments.
2. `DegreeProgramRepository`: Access methods for degree programs.
3. `BatchRepository`: Access methods for student batches.
4. `CourseRepository`: Access methods for courses.
5. `SemesterRepository`: Access methods for semesters.
6. `SectionRepository`: Access methods for sections.
7. `SubjectRepository`: Access methods for subjects.
8. `ElectiveGroupRepository`: Access methods for elective groups.
9. `CurriculumRepository`: Access methods for curriculum mappings.

---

## 3. Services Inventory (`com.smartclassroom.scheduler.modules.academic.service`)
1. `DepartmentService` / `DepartmentServiceImpl`: CRUD and HOD assignment for departments.
2. `DegreeProgramService` / `DegreeProgramServiceImpl`: Management of degree tracks.
3. `CourseService` / `CourseServiceImpl`: Course definition and credit management.
4. `SemesterService` / `SemesterServiceImpl`: Semester term setup.
5. `SectionService` / `SectionServiceImpl`: Section creation and student capacity management.
6. `SubjectService` / `SubjectServiceImpl`: Subject cataloging (Lecture hours, Lab hours, Room requirements).
7. `ElectiveGroupService` / `ElectiveGroupServiceImpl`: Managing elective options and student choices.
8. `CurriculumService` / `CurriculumServiceImpl`: Constructing master academic curriculums.

---

## 4. DTOs Inventory (`com.smartclassroom.scheduler.modules.academic.dto`)
- Department: `DepartmentCreateRequest`, `DepartmentUpdateRequest`, `DepartmentResponse`.
- Degree Program: `DegreeProgramCreateRequest`, `DegreeProgramResponse`.
- Course: `CourseCreateRequest`, `CourseResponse`.
- Semester: `SemesterCreateRequest`, `SemesterResponse`.
- Section: `SectionCreateRequest`, `SectionResponse`.
- Subject: `SubjectCreateRequest`, `SubjectUpdateRequest`, `SubjectResponse`.
- Elective Group: `ElectiveGroupCreateRequest`, `ElectiveGroupResponse`.
- Curriculum: `CurriculumCreateRequest`, `CurriculumResponse`.

---

## 5. Mappers Inventory (`com.smartclassroom.scheduler.modules.academic.mapper`)
1. `DepartmentMapper`
2. `DegreeProgramMapper`
3. `CourseMapper`
4. `SemesterMapper`
5. `SectionMapper`
6. `SubjectMapper`
7. `ElectiveGroupMapper`
8. `CurriculumMapper`

---

## 6. REST Controllers Inventory (`com.smartclassroom.scheduler.modules.academic.controller`)
1. `DepartmentController` (`/api/v1/departments`)
2. `DegreeProgramController` (`/api/v1/programs`)
3. `CourseController` (`/api/v1/courses`)
4. `SemesterController` (`/api/v1/semesters`)
5. `SectionController` (`/api/v1/sections`)
6. `SubjectController` (`/api/v1/subjects`)
7. `ElectiveGroupController` (`/api/v1/electives`)
8. `CurriculumController` (`/api/v1/curriculums`)

---

## 7. Key Business Rules for Phase 6
- **BR-ACAD-01**: Department codes must be unique per institutional tenant.
- **BR-ACAD-02**: A Subject must explicitly declare whether it requires a `LECTURE_HALL` or `LABORATORY`.
- **BR-ACAD-03**: Total weekly lecture hours and lab hours per subject must strictly align with institutional credit policies.
- **BR-ACAD-04**: Elective groups must guarantee non-conflicting time slot prerequisites for registered students.
