# Enterprise Student Management & Enrollment Module Architecture Spec

## 1. Overview
The **Student Management & Enrollment Module** (Phase 11) forms the student lifecycle core of the AI-Powered Smart Classroom & Timetable Scheduler enterprise system. It manages student profiles, admissions, multi-tenant program enrollments, semester progression, section and batch allocation (with capacity enforcement), elective registrations, faculty mentor assignments, academic history tracking, and AI scheduling preparation models.

---

## 2. Entity Relationship Diagram (ERD)

```mermaid
erDiagram
    DEPARTMENT ||--o{ STUDENT : "belongs to"
    PROGRAM ||--o{ STUDENT : "enrolled in"
    SEMESTER ||--o{ STUDENT : "current semester"
    SECTION ||--o{ STUDENT : "allocated section"
    BATCH ||--o{ STUDENT : "allocated batch"
    FACULTY ||--o{ STUDENT : "mentors"
    
    STUDENT ||--o{ STUDENT_ENROLLMENT : "tracks semester history"
    STUDENT ||--o{ STUDENT_ELECTIVE_REGISTRATION : "bids / registers"
    STUDENT ||--o{ STUDENT_MENTOR_ASSIGNMENT : "assigned mentor"
    STUDENT ||--o{ STUDENT_ACADEMIC_HISTORY : "audit history log"

    STUDENT {
        string id PK
        string tenant_id
        string university_registration_number UK
        string roll_number UK
        string admission_number UK
        string full_name
        string email UK
        string current_status
        decimal cgpa
        int earned_credits
        string academic_standing
    }

    STUDENT_ENROLLMENT {
        string id PK
        string student_id FK
        string program_id FK
        string semester_id FK
        string section_id FK
        string batch_id FK
        string academic_year_id FK
        string enrollment_status
        int registered_credits
        decimal gpa
    }

    STUDENT_ELECTIVE_REGISTRATION {
        string id PK
        string student_id FK
        string curriculum_id FK
        string elective_group_id FK
        string subject_id FK
        int preference_priority
        string registration_status
    }

    STUDENT_MENTOR_ASSIGNMENT {
        string id PK
        string student_id FK
        string faculty_id FK
        date assigned_date
        string status
    }
```

---

## 3. Class Diagram

```mermaid
classDiagram
    class StudentEntity {
        +String id
        +String tenantId
        +String universityRegistrationNumber
        +String rollNumber
        +String admissionNumber
        +String fullName
        +String email
        +StudentStatus currentStatus
        +BigDecimal cgpa
        +Integer earnedCredits
        +AcademicStanding academicStanding
    }

    class StudentEnrollmentEntity {
        +String id
        +String studentId
        +String semesterId
        +EnrollmentStatus enrollmentStatus
        +Integer registeredCredits
        +BigDecimal gpa
    }

    class StudentElectiveRegistrationEntity {
        +String id
        +String studentId
        +String electiveGroupId
        +String subjectId
        +Integer preferencePriority
        +ElectiveRegistrationStatus registrationStatus
    }

    class StudentService {
        <<interface>>
        +createStudent()
        +allocateSection()
        +allocateBatch()
        +searchStudents()
        +getStudentTimetableProfile()
        +getStudentConstraintModel()
    }

    StudentService ..> StudentEntity
    StudentEnrollmentEntity "*" -- "1" StudentEntity
    StudentElectiveRegistrationEntity "*" -- "1" StudentEntity
```

---

## 4. Workflows

### 4.1 Admission & Enrollment Sequence
1. Admin posts student admission request with registration number, roll number, department, and program.
2. `StudentService` validates uniqueness of registration, roll, admission numbers, and email across active tenant records.
3. System verifies section capacity limits if section is specified.
4. Student record is created in `students` table, and an `ADMISSION` event is logged in `student_academic_histories`.

### 4.2 Semester Progression & Promotion Flow
1. Admin initiates semester promotion.
2. System checks that current student status is `ACTIVE` or `PROMOTED`.
3. Student's `semester_id` is updated, status is marked `PROMOTED`, and a `PROMOTION` event is persisted.
4. Graduation processing validates that earned credits exceed the mandatory 120 credit threshold.

---

## 5. REST API Catalog

| HTTP Method | Endpoint | Description | Role Required |
|---|---|---|---|
| `POST` | `/api/v1/students` | Admit a new student profile | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `PUT` | `/api/v1/students/{id}` | Update student profile details | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `DELETE` | `/api/v1/students/{id}` | Soft-delete a student profile | `SUPER_ADMIN`, `ADMIN` |
| `POST` | `/api/v1/students/{id}/restore` | Restore soft-deleted student | `SUPER_ADMIN`, `ADMIN` |
| `PUT` | `/api/v1/students/{id}/section` | Allocate section with capacity validation | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `POST` | `/api/v1/students/search` | Multi-criteria paginated student search | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `POST` | `/api/v1/students/enrollments/student/{studentId}` | Enroll student into semester track | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `POST` | `/api/v1/students/electives/student/{studentId}` | Register elective subject choice | `SUPER_ADMIN`, `ADMIN`, `HOD`, `STUDENT` |
| `POST` | `/api/v1/students/mentors/student/{studentId}` | Assign faculty mentor to student | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `POST` | `/api/v1/students/progress/student/{studentId}/promote` | Promote student to next semester | `SUPER_ADMIN`, `ADMIN`, `HOD` |
| `POST` | `/api/v1/students/progress/student/{studentId}/graduate` | Process graduation (120 credit check) | `SUPER_ADMIN`, `ADMIN`, `HOD` |

---

## 6. Business Rules
1. **Unique Identification**: Registration Number, Roll Number, Admission Number, and Email must be unique per tenant.
2. **Section Capacity Protection**: Sections cannot exceed `maxCapacity` limits defined in the Section master.
3. **Elective Selection Thresholds**: Registrations per elective group cannot exceed the group's `maximumSelection`.
4. **Graduation Prerequisite**: Students cannot graduate unless earned credits >= 120.
