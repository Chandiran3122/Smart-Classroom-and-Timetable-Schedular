-- =============================================================================
-- FLYWAY DATABASE MIGRATION SCRIPT: V6__department_tables.sql
-- PROJECT: AI-Powered Smart Classroom & Timetable Scheduler
-- MODULE: Enterprise Department Management
-- ENGINE: InnoDB | CHARSET: utf8mb4 | COLLATE: utf8mb4_unicode_ci
-- =============================================================================

SET FOREIGN_KEY_CHECKS = 0;

-- ALTER DEPARTMENTS TABLE TO ADD ENTERPRISE MANAGEMENT & SOFT-DELETE COLUMNS
ALTER TABLE departments 
    ADD COLUMN short_name VARCHAR(50),
    ADD COLUMN description VARCHAR(500),
    ADD COLUMN department_type VARCHAR(50) NOT NULL DEFAULT 'ACADEMIC',
    ADD COLUMN school_name VARCHAR(100),
    ADD COLUMN contact_email VARCHAR(255),
    ADD COLUMN contact_phone VARCHAR(50),
    ADD COLUMN office_location VARCHAR(255),
    ADD COLUMN status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    ADD COLUMN is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN deleted_at TIMESTAMP NULL,
    ADD COLUMN deleted_by VARCHAR(36),
    ADD COLUMN created_by VARCHAR(36),
    ADD COLUMN updated_by VARCHAR(36),
    ADD COLUMN version BIGINT NOT NULL DEFAULT 0,
    ADD UNIQUE KEY uk_depts_tenant_name (tenant_id, name);

SET FOREIGN_KEY_CHECKS = 1;
