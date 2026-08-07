-- =============================================================================
-- FLYWAY DATABASE MIGRATION SCRIPT: V7__program_course_tables.sql
-- PROJECT: AI-Powered Smart Classroom & Timetable Scheduler
-- MODULE: Enterprise Program & Course Management
-- ENGINE: InnoDB | CHARSET: utf8mb4 | COLLATE: utf8mb4_unicode_ci
-- =============================================================================

SET FOREIGN_KEY_CHECKS = 0;

-- 1. CREATE PROGRAMS TABLE
CREATE TABLE IF NOT EXISTS programs (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    short_name VARCHAR(50),
    description VARCHAR(500),
    program_level VARCHAR(50) NOT NULL DEFAULT 'UG',
    duration INT NOT NULL DEFAULT 4,
    duration_unit VARCHAR(20) NOT NULL DEFAULT 'YEARS',
    credits_required INT NOT NULL DEFAULT 160,
    coordinator_user_id VARCHAR(36),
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
    UNIQUE KEY uk_programs_tenant_code (tenant_id, code),
    UNIQUE KEY uk_programs_tenant_name (tenant_id, name),
    CONSTRAINT fk_programs_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    CONSTRAINT fk_programs_dept FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE RESTRICT,
    CONSTRAINT fk_programs_coord FOREIGN KEY (coordinator_user_id) REFERENCES users (id) ON DELETE SET NULL,
    INDEX idx_programs_tenant (tenant_id),
    INDEX idx_programs_dept (department_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. ALTER COURSES TABLE TO ADD ENTERPRISE MANAGEMENT & PROGRAM RELATION
ALTER TABLE courses
    ADD COLUMN tenant_id VARCHAR(36) NOT NULL AFTER id,
    ADD COLUMN program_id VARCHAR(36) AFTER department_id,
    ADD COLUMN short_name VARCHAR(50) AFTER title,
    ADD COLUMN course_type VARCHAR(50) NOT NULL DEFAULT 'CORE',
    ADD COLUMN theory_hours INT NOT NULL DEFAULT 3,
    ADD COLUMN practical_hours INT NOT NULL DEFAULT 0,
    ADD COLUMN tutorial_hours INT NOT NULL DEFAULT 0,
    ADD COLUMN description VARCHAR(500),
    ADD COLUMN status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    ADD COLUMN is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN deleted_at TIMESTAMP NULL,
    ADD COLUMN deleted_by VARCHAR(36),
    ADD COLUMN created_by VARCHAR(36),
    ADD COLUMN updated_by VARCHAR(36),
    ADD COLUMN version BIGINT NOT NULL DEFAULT 0,
    ADD COLUMN updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    ADD UNIQUE KEY uk_courses_tenant_code (tenant_id, code),
    ADD CONSTRAINT fk_courses_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    ADD CONSTRAINT fk_courses_program FOREIGN KEY (program_id) REFERENCES programs (id) ON DELETE RESTRICT,
    ADD INDEX idx_courses_tenant (tenant_id),
    ADD INDEX idx_courses_program (program_id);

SET FOREIGN_KEY_CHECKS = 1;
