-- =============================================================================
-- FLYWAY DATABASE MIGRATION SCRIPT: V5__admin_module_tables.sql
-- PROJECT: AI-Powered Smart Classroom & Timetable Scheduler
-- MODULE: Enterprise Admin Module
-- ENGINE: InnoDB | CHARSET: utf8mb4 | COLLATE: utf8mb4_unicode_ci
-- =============================================================================

SET FOREIGN_KEY_CHECKS = 0;

-- 1. ACADEMIC_YEARS TABLE
CREATE TABLE IF NOT EXISTS academic_years (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    name VARCHAR(100) NOT NULL,
    code VARCHAR(50) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    is_current BOOLEAN NOT NULL DEFAULT FALSE,
    status VARCHAR(30) NOT NULL DEFAULT 'PLANNED', -- PLANNED, ACTIVE, COMPLETED, ARCHIVED
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_ay_tenant_code (tenant_id, code),
    CONSTRAINT fk_ay_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    INDEX idx_ay_tenant_status (tenant_id, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. WORKING_DAYS_CONFIG TABLE
CREATE TABLE IF NOT EXISTS working_days_config (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    day_of_week VARCHAR(20) NOT NULL, -- MONDAY through SUNDAY
    is_working_day BOOLEAN NOT NULL DEFAULT TRUE,
    start_time TIME NOT NULL DEFAULT '08:00:00',
    end_time TIME NOT NULL DEFAULT '17:00:00',
    lunch_start_time TIME NOT NULL DEFAULT '12:00:00',
    lunch_end_time TIME NOT NULL DEFAULT '13:00:00',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_wd_tenant_day (tenant_id, day_of_week),
    CONSTRAINT fk_wd_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. HOLIDAYS TABLE
CREATE TABLE IF NOT EXISTS holidays (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    name VARCHAR(255) NOT NULL,
    holiday_date DATE NOT NULL,
    holiday_type VARCHAR(50) NOT NULL DEFAULT 'NATIONAL', -- NATIONAL, INSTITUTIONAL, EMERGENCY, REGIONAL
    is_recurring BOOLEAN NOT NULL DEFAULT FALSE,
    description VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_hol_tenant_date (tenant_id, holiday_date),
    CONSTRAINT fk_hol_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE CASCADE,
    INDEX idx_hol_date (holiday_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. STORED_FILES TABLE
CREATE TABLE IF NOT EXISTS stored_files (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    original_name VARCHAR(255) NOT NULL,
    content_type VARCHAR(100) NOT NULL,
    file_size BIGINT NOT NULL,
    file_path VARCHAR(500) NOT NULL,
    storage_type VARCHAR(30) NOT NULL DEFAULT 'LOCAL', -- LOCAL, S3
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_file_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE CASCADE,
    INDEX idx_file_tenant (tenant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. ALTER TENANTS TABLE TO ADD INSTITUTION PROFILE METADATA
ALTER TABLE tenants 
    ADD COLUMN logo_url VARCHAR(500),
    ADD COLUMN contact_email VARCHAR(255),
    ADD COLUMN contact_phone VARCHAR(50),
    ADD COLUMN address TEXT,
    ADD COLUMN website VARCHAR(255),
    ADD COLUMN timezone VARCHAR(50) DEFAULT 'UTC',
    ADD COLUMN locale VARCHAR(20) DEFAULT 'en_US';

SET FOREIGN_KEY_CHECKS = 1;
