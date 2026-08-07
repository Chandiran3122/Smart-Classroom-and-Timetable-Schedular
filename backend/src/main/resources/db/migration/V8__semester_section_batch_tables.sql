-- =============================================================================
-- FLYWAY DATABASE MIGRATION SCRIPT: V8__semester_section_batch_tables.sql
-- PROJECT: AI-Powered Smart Classroom & Timetable Scheduler
-- MODULE: Enterprise Semester, Academic Term, Section & Batch Management
-- ENGINE: InnoDB | CHARSET: utf8mb4 | COLLATE: utf8mb4_unicode_ci
-- =============================================================================

SET FOREIGN_KEY_CHECKS = 0;

-- 1. CREATE ACADEMIC TERMS TABLE
CREATE TABLE IF NOT EXISTS academic_terms (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    academic_year_id VARCHAR(36) NOT NULL,
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    term_type VARCHAR(50) NOT NULL DEFAULT 'ODD',
    is_current BOOLEAN NOT NULL DEFAULT FALSE,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    description VARCHAR(500),
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMP NULL,
    deleted_by VARCHAR(36),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_terms_tenant_code (tenant_id, code),
    CONSTRAINT fk_terms_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    CONSTRAINT fk_terms_year FOREIGN KEY (academic_year_id) REFERENCES academic_years (id) ON DELETE RESTRICT,
    INDEX idx_terms_tenant (tenant_id),
    INDEX idx_terms_year (academic_year_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. CREATE SEMESTERS TABLE
CREATE TABLE IF NOT EXISTS semesters (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    program_id VARCHAR(36) NOT NULL,
    academic_term_id VARCHAR(36) NOT NULL,
    semester_number INT NOT NULL,
    name VARCHAR(255) NOT NULL,
    duration INT NOT NULL DEFAULT 16,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    max_credits INT NOT NULL DEFAULT 24,
    min_credits INT NOT NULL DEFAULT 12,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    display_order INT NOT NULL DEFAULT 1,
    description VARCHAR(500),
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMP NULL,
    deleted_by VARCHAR(36),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_semesters_prog_num (program_id, semester_number),
    CONSTRAINT fk_semesters_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    CONSTRAINT fk_semesters_prog FOREIGN KEY (program_id) REFERENCES programs (id) ON DELETE RESTRICT,
    CONSTRAINT fk_semesters_term FOREIGN KEY (academic_term_id) REFERENCES academic_terms (id) ON DELETE RESTRICT,
    INDEX idx_semesters_tenant (tenant_id),
    INDEX idx_semesters_prog (program_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. DROP OR ALTER SECTIONS TABLE
DROP TABLE IF EXISTS sections;
CREATE TABLE sections (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    program_id VARCHAR(36) NOT NULL,
    semester_id VARCHAR(36) NOT NULL,
    academic_year_id VARCHAR(36),
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    max_capacity INT NOT NULL DEFAULT 60,
    current_capacity INT NOT NULL DEFAULT 0,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    description VARCHAR(500),
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMP NULL,
    deleted_by VARCHAR(36),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_sections_tenant_code (tenant_id, code),
    CONSTRAINT fk_sections_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    CONSTRAINT fk_sections_dept FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE RESTRICT,
    CONSTRAINT fk_sections_prog FOREIGN KEY (program_id) REFERENCES programs (id) ON DELETE RESTRICT,
    CONSTRAINT fk_sections_sem FOREIGN KEY (semester_id) REFERENCES semesters (id) ON DELETE RESTRICT,
    INDEX idx_sections_tenant (tenant_id),
    INDEX idx_sections_sem (semester_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. CREATE BATCHES TABLE
CREATE TABLE IF NOT EXISTS batches (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    program_id VARCHAR(36) NOT NULL,
    semester_id VARCHAR(36),
    section_id VARCHAR(36),
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    admission_year INT NOT NULL,
    graduation_year INT NOT NULL,
    current_strength INT NOT NULL DEFAULT 0,
    max_strength INT NOT NULL DEFAULT 60,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    description VARCHAR(500),
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    deleted_at TIMESTAMP NULL,
    deleted_by VARCHAR(36),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_batches_tenant_code (tenant_id, code),
    CONSTRAINT fk_batches_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    CONSTRAINT fk_batches_dept FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE RESTRICT,
    CONSTRAINT fk_batches_prog FOREIGN KEY (program_id) REFERENCES programs (id) ON DELETE RESTRICT,
    CONSTRAINT fk_batches_sem FOREIGN KEY (semester_id) REFERENCES semesters (id) ON DELETE SET NULL,
    CONSTRAINT fk_batches_sec FOREIGN KEY (section_id) REFERENCES sections (id) ON DELETE SET NULL,
    INDEX idx_batches_tenant (tenant_id),
    INDEX idx_batches_prog (program_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

SET FOREIGN_KEY_CHECKS = 1;
