-- =========================================================
-- Phase 10 DDL Migration: Enterprise Faculty & Workload Module
-- =========================================================

CREATE TABLE IF NOT EXISTS faculties (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    employee_code VARCHAR(50) NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    gender VARCHAR(20),
    date_of_birth DATE,
    email VARCHAR(150) NOT NULL,
    phone_number VARCHAR(30),
    designation VARCHAR(50) NOT NULL,
    employment_type VARCHAR(50) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    institution_name VARCHAR(150),
    date_of_joining DATE,
    experience_years INT DEFAULT 0,
    highest_qualification VARCHAR(100),
    specialization VARCHAR(255),
    research_area VARCHAR(255),
    office_room VARCHAR(50),
    office_extension VARCHAR(30),
    office_hours_json TEXT,
    employment_status VARCHAR(50) DEFAULT 'ACTIVE',
    profile_photo_url VARCHAR(255),
    biography TEXT,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME(6),
    deleted_by VARCHAR(36),
    version BIGINT DEFAULT 0,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_faculties_tenant_emp_code UNIQUE (tenant_id, employee_code),
    CONSTRAINT uk_faculties_tenant_email UNIQUE (tenant_id, email),
    CONSTRAINT fk_faculties_department FOREIGN KEY (department_id) REFERENCES departments(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_faculties_tenant_dept ON faculties(tenant_id, department_id);
CREATE INDEX idx_faculties_status ON faculties(employment_status);

CREATE TABLE IF NOT EXISTS faculty_qualifications (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    faculty_id VARCHAR(36) NOT NULL,
    qualification_type VARCHAR(50) NOT NULL,
    degree_name VARCHAR(150) NOT NULL,
    institution_name VARCHAR(150) NOT NULL,
    year_of_passing INT NOT NULL,
    specialization VARCHAR(150),
    grade_or_gpa VARCHAR(20),
    document_url VARCHAR(255),
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_qualifications_faculty FOREIGN KEY (faculty_id) REFERENCES faculties(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_qualifications_faculty ON faculty_qualifications(faculty_id);

CREATE TABLE IF NOT EXISTS faculty_subject_mappings (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    faculty_id VARCHAR(36) NOT NULL,
    subject_id VARCHAR(36) NOT NULL,
    teaching_priority VARCHAR(50) NOT NULL DEFAULT 'PRIMARY',
    is_qualified BOOLEAN DEFAULT TRUE,
    min_qualification_met BOOLEAN DEFAULT TRUE,
    max_teaching_hours_per_week INT DEFAULT 16,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_faculty_subject UNIQUE (faculty_id, subject_id),
    CONSTRAINT fk_fsm_faculty FOREIGN KEY (faculty_id) REFERENCES faculties(id) ON DELETE CASCADE,
    CONSTRAINT fk_fsm_subject FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_fsm_faculty ON faculty_subject_mappings(faculty_id);

CREATE TABLE IF NOT EXISTS faculty_availabilities (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    faculty_id VARCHAR(36) NOT NULL,
    day_of_week VARCHAR(20) NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    availability_type VARCHAR(50) NOT NULL DEFAULT 'AVAILABLE',
    is_recurring BOOLEAN DEFAULT TRUE,
    specific_date DATE,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_avail_faculty FOREIGN KEY (faculty_id) REFERENCES faculties(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_avail_faculty_day ON faculty_availabilities(faculty_id, day_of_week);

CREATE TABLE IF NOT EXISTS faculty_preferences (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    faculty_id VARCHAR(36) NOT NULL UNIQUE,
    preferred_shift VARCHAR(50) DEFAULT 'FLEXIBLE',
    max_consecutive_classes INT DEFAULT 3,
    max_daily_classes INT DEFAULT 4,
    max_continuous_hours INT DEFAULT 4,
    preferred_break_time_json VARCHAR(255),
    preferred_classroom_types_json TEXT,
    preferred_laboratory_types_json TEXT,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_pref_faculty FOREIGN KEY (faculty_id) REFERENCES faculties(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS faculty_workloads (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    faculty_id VARCHAR(36) NOT NULL UNIQUE,
    academic_term_id VARCHAR(36),
    max_weekly_hours INT DEFAULT 20,
    min_weekly_hours INT DEFAULT 10,
    lecture_hours INT DEFAULT 0,
    lab_hours INT DEFAULT 0,
    tutorial_hours INT DEFAULT 0,
    admin_hours INT DEFAULT 0,
    research_hours INT DEFAULT 0,
    mentoring_hours INT DEFAULT 0,
    current_assigned_hours INT DEFAULT 0,
    remaining_capacity INT DEFAULT 20,
    is_overloaded BOOLEAN DEFAULT FALSE,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_workload_faculty FOREIGN KEY (faculty_id) REFERENCES faculties(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS faculty_mentorships (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    faculty_id VARCHAR(36) NOT NULL,
    batch_id VARCHAR(36),
    section_id VARCHAR(36),
    max_mentees INT DEFAULT 30,
    current_mentees INT DEFAULT 0,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_mentor_faculty FOREIGN KEY (faculty_id) REFERENCES faculties(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
