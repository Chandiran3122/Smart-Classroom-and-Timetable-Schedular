# Phase 9 Preparation Specification: Subject & Curriculum Management

## Overview
This document specifies the design blueprint and required class inventory for **Phase 9: Subject & Curriculum Management**. The Subject & Curriculum Management module defines academic subjects, credit structures, theory/lab/tutorial allocations, prerequisite prerequisite matrices, and master curriculum mappings.

> [!NOTE]
> This specification details the structural design for Phase 9. No classes defined in this document are implemented in Phase 8.

---

## 1. Entities Inventory (`com.smartclassroom.scheduler.modules.subjectcurriculum.entity`)
1. `SubjectEntity`: Represents academic subjects (e.g. CS101-T Data Structures Theory, CS101-L Data Structures Lab).
2. `SubjectCategory`: Enum (`THEORY`, `PRACTICAL_LAB`, `TUTORIAL`, `PROJECT_WORK`, `VIVA_VOCE`).
3. `CurriculumEntity`: Master curriculum mapping connecting Program, Semester, Course, and Subject.
4. `SubjectPrerequisiteEntity`: Prerequisite dependency rules between subjects.

---

## 2. Repositories Inventory (`com.smartclassroom.scheduler.modules.subjectcurriculum.repository`)
1. `SubjectRepository`: Access methods for subjects.
2. `CurriculumRepository`: Access methods for curriculums.
3. `SubjectPrerequisiteRepository`: Access methods for prerequisites.

---

## 3. Services Inventory (`com.smartclassroom.scheduler.modules.subjectcurriculum.service`)
1. `SubjectService` / `SubjectServiceImpl`: Subject cataloging, credit calculation, room requirements.
2. `CurriculumService` / `CurriculumServiceImpl`: Curriculum mapping and semester track assembly.
3. `PrerequisiteService` / `PrerequisiteServiceImpl`: Cyclical prerequisite validation and eligibility checking.

---

## 4. DTOs Inventory (`com.smartclassroom.scheduler.modules.subjectcurriculum.dto`)
- Subject: `SubjectCreateRequest`, `SubjectUpdateRequest`, `SubjectResponse`, `SubjectSearchRequest`.
- Curriculum: `CurriculumCreateRequest`, `CurriculumResponse`.
- Prerequisite: `PrerequisiteCreateRequest`, `PrerequisiteResponse`.

---

## 5. REST Controllers Inventory (`com.smartclassroom.scheduler.modules.subjectcurriculum.controller`)
1. `SubjectController` (`/api/v1/subjects`)
2. `CurriculumController` (`/api/v1/curriculums`)
3. `PrerequisiteController` (`/api/v1/prerequisites`)

---

## 6. Key Business Rules for Phase 9
- **BR-SUB-01**: Subject codes must be unique across the tenant.
- **BR-SUB-02**: Practical/Lab subjects must explicitly flag `requiresLaboratory = true` and specify lab equipment tags.
- **BR-CURR-01**: A Semester's total subject credits cannot exceed the program's configured `maxCredits` limit.
- **BR-PREREQ-01**: Prerequisite graphs must be acyclic (DAG).
