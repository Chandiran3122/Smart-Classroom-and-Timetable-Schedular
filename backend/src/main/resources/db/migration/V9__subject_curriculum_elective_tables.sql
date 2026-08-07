-- =============================================================================
-- FLYWAY DATABASE MIGRATION SCRIPT: V9__subject_curriculum_elective_tables.sql
-- PROJECT: AI-Powered Smart Classroom & Timetable Scheduler
-- MODULE: Enterprise Subject, Curriculum & Elective Management
-- ENGINE: InnoDB | CHARSET: utf8mb4 | COLLATE: utf8mb4_unicode_ci
-- =============================================================================

SET FOREIGN_KEY_CHECKS = 0;

-- 1. CREATE SUBJECTS TABLE
CREATE TABLE IF NOT EXISTS subjects (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    program_id VARCHAR(36),
    semester_id VARCHAR(36),
    academic_term_id VARCHAR(36),
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    short_name VARCHAR(50),
    description VARCHAR(1000),
    credits INT NOT NULL DEFAULT 3,
    lecture_hours_per_week INT NOT NULL DEFAULT 3,
    tutorial_hours_per_week INT NOT NULL DEFAULT 0,
    practical_hours_per_week INT NOT NULL DEFAULT 0,
    total_weekly_hours INT NOT NULL DEFAULT 3,
    subject_category VARCHAR(50) NOT NULL DEFAULT 'CORE',
    subject_type VARCHAR(50) NOT NULL DEFAULT 'THEORY',
    difficulty_level VARCHAR(30) NOT NULL DEFAULT 'INTERMEDIATE',
    requires_laboratory BOOLEAN NOT NULL DEFAULT FALSE,
    equipment_tags_json VARCHAR(500),
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMP NULL,
    deleted_by VARCHAR(36),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_subjects_tenant_code (tenant_id, code),
    CONSTRAINT fk_subjects_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    CONSTRAINT fk_subjects_dept FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE RESTRICT,
    CONSTRAINT fk_subjects_prog FOREIGN KEY (program_id) REFERENCES programs (id) ON DELETE SET NULL,
    INDEX idx_subjects_tenant (tenant_id),
    INDEX idx_subjects_dept (department_id),
    INDEX idx_subjects_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. CREATE CURRICULUMS TABLE
CREATE TABLE IF NOT EXISTS curriculums (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    program_id VARCHAR(36) NOT NULL,
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    academic_regulation VARCHAR(100) NOT NULL,
    academic_year_id VARCHAR(36),
    effective_from DATE NOT NULL,
    effective_to DATE,
    total_credits INT NOT NULL DEFAULT 160,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    version_number INT NOT NULL DEFAULT 1,
    description VARCHAR(1000),
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMP NULL,
    deleted_by VARCHAR(36),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_curriculums_tenant_code (tenant_id, code),
    CONSTRAINT fk_curriculums_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    CONSTRAINT fk_curriculums_dept FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE RESTRICT,
    CONSTRAINT fk_curriculums_prog FOREIGN KEY (program_id) REFERENCES programs (id) ON DELETE RESTRICT,
    INDEX idx_curriculums_tenant (tenant_id),
    INDEX idx_curriculums_prog (program_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. CREATE CURRICULUM SUBJECT MAPPING TABLE
CREATE TABLE IF NOT EXISTS curriculum_subjects (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    curriculum_id VARCHAR(36) NOT NULL,
    semester_id VARCHAR(36) NOT NULL,
    subject_id VARCHAR(36) NOT NULL,
    semester_number INT NOT NULL,
    credits INT NOT NULL,
    lecture_hours INT NOT NULL,
    tutorial_hours INT NOT NULL DEFAULT 0,
    practical_hours INT NOT NULL DEFAULT 0,
    is_mandatory BOOLEAN NOT NULL DEFAULT TRUE,
    evaluation_scheme_json TEXT,
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_curr_sem_subj (curriculum_id, semester_id, subject_id),
    CONSTRAINT fk_curr_subj_curr FOREIGN KEY (curriculum_id) REFERENCES curriculums (id) ON DELETE CASCADE,
    CONSTRAINT fk_curr_subj_sem FOREIGN KEY (semester_id) REFERENCES semesters (id) ON DELETE RESTRICT,
    CONSTRAINT fk_curr_subj_subj FOREIGN KEY (subject_id) REFERENCES subjects (id) ON DELETE RESTRICT,
    INDEX idx_curr_subj_curr (curriculum_id),
    INDEX idx_curr_subj_sem (semester_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. CREATE SUBJECT PREREQUISITES TABLE
CREATE TABLE IF NOT EXISTS subject_prerequisites (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    subject_id VARCHAR(36) NOT NULL,
    prerequisite_subject_id VARCHAR(36) NOT NULL,
    prerequisite_type VARCHAR(30) NOT NULL DEFAULT 'PREREQUISITE',
    minimum_grade VARCHAR(10) DEFAULT 'D',
    is_mandatory BOOLEAN NOT NULL DEFAULT TRUE,
    description VARCHAR(500),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_subj_prereq (subject_id, prerequisite_subject_id),
    CONSTRAINT fk_prereq_target FOREIGN KEY (subject_id) REFERENCES subjects (id) ON DELETE CASCADE,
    CONSTRAINT fk_prereq_source FOREIGN KEY (prerequisite_subject_id) REFERENCES subjects (id) ON DELETE CASCADE,
    INDEX idx_prereq_target (subject_id),
    INDEX idx_prereq_source (prerequisite_subject_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. CREATE ELECTIVE GROUPS TABLE
CREATE TABLE IF NOT EXISTS elective_groups (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    curriculum_id VARCHAR(36) NOT NULL,
    semester_id VARCHAR(36) NOT NULL,
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    elective_type VARCHAR(50) NOT NULL DEFAULT 'PROFESSIONAL_ELECTIVE',
    minimum_selection INT NOT NULL DEFAULT 1,
    maximum_selection INT NOT NULL DEFAULT 1,
    total_credits INT NOT NULL DEFAULT 3,
    description VARCHAR(500),
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMP NULL,
    deleted_by VARCHAR(36),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_elective_groups_code (tenant_id, curriculum_id, code),
    CONSTRAINT fk_eg_curr FOREIGN KEY (curriculum_id) REFERENCES curriculums (id) ON DELETE CASCADE,
    CONSTRAINT fk_eg_sem FOREIGN KEY (semester_id) REFERENCES semesters (id) ON DELETE RESTRICT,
    INDEX idx_eg_curr (curriculum_id),
    INDEX idx_eg_sem (semester_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 6. CREATE ELECTIVE GROUP SUBJECTS MAPPING TABLE
CREATE TABLE IF NOT EXISTS elective_group_subjects (
    id VARCHAR(36) NOT NULL,
    elective_group_id VARCHAR(36) NOT NULL,
    subject_id VARCHAR(36) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_eg_subject (elective_group_id, subject_id),
    CONSTRAINT fk_egs_group FOREIGN KEY (elective_group_id) REFERENCES elective_groups (id) ON DELETE CASCADE,
    CONSTRAINT fk_egs_subject FOREIGN KEY (subject_id) REFERENCES subjects (id) ON DELETE CASCADE,
    INDEX idx_egs_group (elective_group_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

SET FOREIGN_KEY_CHECKS = 1;
