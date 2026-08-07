-- Phase 16: Expand Leave System, Closures and Snapshots
-- V16_1__expand_leave_and_closures.sql

-- ============================================================
-- TABLE: faculty_leave_balances
-- Tracks remaining and allocated leave balances for faculty
-- ============================================================
CREATE TABLE IF NOT EXISTS faculty_leave_balances (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    faculty_id          VARCHAR(36)     NOT NULL,
    leave_type          VARCHAR(30)     NOT NULL,
    allocated_days      INT             NOT NULL DEFAULT 0,
    used_days           INT             NOT NULL DEFAULT 0,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_faculty_leave_type (tenant_id, faculty_id, leave_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Faculty leave balances per leave type';

-- ============================================================
-- TABLE: university_emergency_events
-- Tracks emergency closures, holiday declarations, weather closures, exam blocks
-- ============================================================
CREATE TABLE IF NOT EXISTS university_emergency_events (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    event_type          VARCHAR(30)     NOT NULL, -- HOLIDAY, WEATHER_CLOSURE, UNIVERSITY_EVENT, EXAM_BLOCK, INFRASTRUCTURE_FAILURE
    start_date_time     TIMESTAMP       NOT NULL,
    end_date_time       TIMESTAMP       NOT NULL,
    description         TEXT            DEFAULT NULL,
    is_active           BOOLEAN         NOT NULL DEFAULT TRUE,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='University-wide emergency closure events';

-- ============================================================
-- TABLE: timetable_snapshots
-- Stores snapshots of timetable entry states for version management and rollback
-- ============================================================
CREATE TABLE IF NOT EXISTS timetable_snapshots (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    timetable_id        VARCHAR(36)     NOT NULL,
    snapshot_tag        VARCHAR(100)    NOT NULL, -- e.g., 'BEFORE_REGEN_2026-07-24'
    serialized_entries  LONGTEXT        NOT NULL, -- JSON payload of timetable entries
    created_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Timetable entry state snapshots for rollback';
