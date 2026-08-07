-- Phase 19: Enterprise Faculty Portal & Teaching Management
-- V19__faculty_portal_tables.sql

-- ============================================================
-- TABLE: class_notes
-- Faculty notes recorded for specific class sessions
-- ============================================================
CREATE TABLE IF NOT EXISTS class_notes (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    timetable_entry_id  VARCHAR(36)     NOT NULL,
    faculty_id          VARCHAR(36)     NOT NULL,
    note_date           DATE            NOT NULL,
    content             TEXT            NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_class_note_session (tenant_id, timetable_entry_id, note_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Faculty notes for specific class sessions';

-- ============================================================
-- TABLE: audit_logs
-- System auditable actions logged for tracking
-- ============================================================
CREATE TABLE IF NOT EXISTS audit_logs (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    user_id             VARCHAR(36)     NOT NULL,
    action              VARCHAR(100)    NOT NULL, -- DASHBOARD_VIEWED, ATTENDANCE_MARKED, ATTENDANCE_UPDATED, LEAVE_APPLIED, RESOURCE_UPLOADED, CLASS_UPDATED
    details             TEXT            DEFAULT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='System auditable actions log';

-- ============================================================
-- ALTER TABLE: learning_resources
-- Add version column to support learning materials versioning
-- ============================================================
ALTER TABLE learning_resources ADD COLUMN IF NOT EXISTS version INT NOT NULL DEFAULT 1;
