-- =========================================================
-- Phase 13 DDL Migration: Enterprise Timetable Engine Foundation
-- =========================================================

CREATE TABLE IF NOT EXISTS time_slots (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    slot_number INT NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    duration_minutes INT NOT NULL DEFAULT 60,
    working_day VARCHAR(20) NOT NULL,
    is_break_slot BOOLEAN DEFAULT FALSE,
    is_lunch_slot BOOLEAN DEFAULT FALSE,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_time_slots_tenant_num_day UNIQUE (tenant_id, slot_number, working_day)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_time_slots_tenant ON time_slots(tenant_id);

CREATE TABLE IF NOT EXISTS timetables (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    academic_year_id VARCHAR(36) NOT NULL,
    academic_term_id VARCHAR(36) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    program_id VARCHAR(36) NOT NULL,
    semester_id VARCHAR(36) NOT NULL,
    section_id VARCHAR(36),
    batch_id VARCHAR(36),
    version_number INT DEFAULT 1,
    status VARCHAR(50) DEFAULT 'DRAFT',
    generation_date DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    generated_by VARCHAR(36),
    is_published BOOLEAN DEFAULT FALSE,
    is_locked BOOLEAN DEFAULT FALSE,
    description TEXT,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME(6),
    deleted_by VARCHAR(36),
    version BIGINT DEFAULT 0,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_timetables_tenant ON timetables(tenant_id);
CREATE INDEX idx_timetables_sem_sec ON timetables(semester_id, section_id);

CREATE TABLE IF NOT EXISTS timetable_entries (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    timetable_id VARCHAR(36) NOT NULL,
    day_of_week VARCHAR(20) NOT NULL,
    time_slot_id VARCHAR(36) NOT NULL,
    subject_id VARCHAR(36) NOT NULL,
    faculty_id VARCHAR(36) NOT NULL,
    section_id VARCHAR(36) NOT NULL,
    batch_id VARCHAR(36),
    room_id VARCHAR(36) NOT NULL,
    laboratory_id VARCHAR(36),
    duration_minutes INT DEFAULT 60,
    entry_type VARCHAR(50) DEFAULT 'LECTURE',
    priority INT DEFAULT 1,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_te_timetable FOREIGN KEY (timetable_id) REFERENCES timetables(id) ON DELETE CASCADE,
    CONSTRAINT fk_te_slot FOREIGN KEY (time_slot_id) REFERENCES time_slots(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_te_timetable ON timetable_entries(timetable_id);
CREATE INDEX idx_te_fac_slot ON timetable_entries(faculty_id, time_slot_id);
CREATE INDEX idx_te_room_slot ON timetable_entries(room_id, time_slot_id);

CREATE TABLE IF NOT EXISTS timetable_conflicts (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    timetable_id VARCHAR(36) NOT NULL,
    conflict_type VARCHAR(50) NOT NULL,
    severity VARCHAR(20) NOT NULL DEFAULT 'HARD',
    description VARCHAR(255) NOT NULL,
    penalty_score INT DEFAULT 100,
    entity_ids_json TEXT,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    CONSTRAINT fk_tc_timetable FOREIGN KEY (timetable_id) REFERENCES timetables(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_tc_timetable ON timetable_conflicts(timetable_id);
