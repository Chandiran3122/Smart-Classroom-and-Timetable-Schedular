-- =========================================================
-- Phase 11 DDL Migration: Enterprise Student & Enrollment Module
-- =========================================================

CREATE TABLE IF NOT EXISTS students (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    university_registration_number VARCHAR(50) NOT NULL,
    roll_number VARCHAR(50) NOT NULL,
    admission_number VARCHAR(50) NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    gender VARCHAR(20),
    date_of_birth DATE,
    blood_group VARCHAR(10),
    nationality VARCHAR(50) DEFAULT 'Indian',
    category VARCHAR(50) DEFAULT 'GENERAL',
    email VARCHAR(150) NOT NULL,
    phone_number VARCHAR(30),
    guardian_name VARCHAR(150),
    guardian_contact VARCHAR(30),
    emergency_contact VARCHAR(30),
    permanent_address TEXT,
    communication_address TEXT,
    admission_date DATE NOT NULL,
    current_academic_year_id VARCHAR(36),
    department_id VARCHAR(36) NOT NULL,
    program_id VARCHAR(36) NOT NULL,
    semester_id VARCHAR(36),
    section_id VARCHAR(36),
    batch_id VARCHAR(36),
    mentor_faculty_id VARCHAR(36),
    current_status VARCHAR(50) DEFAULT 'ACTIVE',
    profile_photo_url VARCHAR(255),
    cgpa DECIMAL(4,2) DEFAULT 0.00,
    earned_credits INT DEFAULT 0,
    academic_standing VARCHAR(50) DEFAULT 'GOOD_STANDING',
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME(6),
    deleted_by VARCHAR(36),
    version BIGINT DEFAULT 0,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_students_tenant_reg UNIQUE (tenant_id, university_registration_number),
    CONSTRAINT uk_students_tenant_roll UNIQUE (tenant_id, roll_number),
    CONSTRAINT uk_students_tenant_admission UNIQUE (tenant_id, admission_number),
    CONSTRAINT uk_students_tenant_email UNIQUE (tenant_id, email),
    CONSTRAINT fk_students_department FOREIGN KEY (department_id) REFERENCES departments(id),
    CONSTRAINT fk_students_program FOREIGN KEY (program_id) REFERENCES programs(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_students_tenant_dept ON students(tenant_id, department_id);
CREATE INDEX idx_students_tenant_program ON students(tenant_id, program_id);
CREATE INDEX idx_students_status ON students(current_status);

CREATE TABLE IF NOT EXISTS student_enrollments (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    student_id VARCHAR(36) NOT NULL,
    program_id VARCHAR(36) NOT NULL,
    semester_id VARCHAR(36) NOT NULL,
    section_id VARCHAR(36),
    batch_id VARCHAR(36),
    academic_year_id VARCHAR(36) NOT NULL,
    enrollment_date DATE NOT NULL,
    enrollment_status VARCHAR(50) NOT NULL DEFAULT 'ENROLLED',
    registered_credits INT DEFAULT 0,
    completed_credits INT DEFAULT 0,
    gpa DECIMAL(4,2) DEFAULT 0.00,
    remarks VARCHAR(255),
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_enroll_student FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_enroll_student ON student_enrollments(student_id);

CREATE TABLE IF NOT EXISTS student_elective_registrations (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    student_id VARCHAR(36) NOT NULL,
    curriculum_id VARCHAR(36) NOT NULL,
    elective_group_id VARCHAR(36) NOT NULL,
    subject_id VARCHAR(36) NOT NULL,
    preference_priority INT DEFAULT 1,
    registration_status VARCHAR(50) DEFAULT 'APPROVED',
    remarks VARCHAR(255),
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_student_elective UNIQUE (student_id, elective_group_id, subject_id),
    CONSTRAINT fk_ser_student FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_ser_student ON student_elective_registrations(student_id);

CREATE TABLE IF NOT EXISTS student_academic_histories (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    student_id VARCHAR(36) NOT NULL,
    event_type VARCHAR(50) NOT NULL,
    from_semester_id VARCHAR(36),
    to_semester_id VARCHAR(36),
    from_section_id VARCHAR(36),
    to_section_id VARCHAR(36),
    event_description VARCHAR(255),
    recorded_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    recorded_by VARCHAR(36),
    CONSTRAINT fk_sah_student FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_sah_student ON student_academic_histories(student_id);

CREATE TABLE IF NOT EXISTS student_mentor_assignments (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    student_id VARCHAR(36) NOT NULL,
    faculty_id VARCHAR(36) NOT NULL,
    assigned_date DATE NOT NULL,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    remarks VARCHAR(255),
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_sma_student FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    CONSTRAINT fk_sma_faculty FOREIGN KEY (faculty_id) REFERENCES faculties(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
