-- Phase 16: Faculty Leave Management, Emergency Substitution & Room Unavailability Tables
-- V16__faculty_leave_substitute_tables.sql

-- ============================================================
-- TABLE: faculty_leave_requests
-- Stores planned and emergency leave requests submitted by faculty
-- ============================================================
CREATE TABLE IF NOT EXISTS faculty_leave_requests (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    faculty_id          VARCHAR(36)     NOT NULL,
    leave_type          VARCHAR(30)     NOT NULL DEFAULT 'PLANNED',
    leave_status        VARCHAR(30)     NOT NULL DEFAULT 'PENDING',
    start_date          DATE            NOT NULL,
    end_date            DATE            NOT NULL,
    reason              TEXT            DEFAULT NULL,
    approved_by         VARCHAR(36)     DEFAULT NULL,
    approved_at         TIMESTAMP       DEFAULT NULL,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_leave_faculty (faculty_id),
    INDEX idx_leave_tenant_dates (tenant_id, start_date, end_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Faculty leave requests and approval routing';

-- ============================================================
-- TABLE: faculty_substitutions
-- Tracks assigned substitute faculty for specific timetable sessions during leave
-- ============================================================
CREATE TABLE IF NOT EXISTS faculty_substitutions (
    id                      VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id               VARCHAR(36)     NOT NULL,
    leave_request_id        VARCHAR(36)     NOT NULL,
    timetable_entry_id      VARCHAR(36)     NOT NULL,
    original_faculty_id     VARCHAR(36)     NOT NULL,
    substitute_faculty_id   VARCHAR(36)     NOT NULL,
    substitution_date       DATE            NOT NULL,
    status                  VARCHAR(30)     NOT NULL DEFAULT 'PROPOSED',
    notes                   TEXT            DEFAULT NULL,
    created_by              VARCHAR(36)     NOT NULL,
    updated_by              VARCHAR(36)     NOT NULL,
    created_at              TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_sub_entry_date (timetable_entry_id, substitution_date),
    INDEX idx_sub_substitute (substitute_faculty_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Faculty substitute assignments for timetable sessions';

-- ============================================================
-- TABLE: room_unavailability_blockouts
-- Tracks room/lab maintenance or event blockout schedules
-- ============================================================
CREATE TABLE IF NOT EXISTS room_unavailability_blockouts (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    room_id             VARCHAR(36)     DEFAULT NULL,
    laboratory_id       VARCHAR(36)     DEFAULT NULL,
    blockout_reason     VARCHAR(30)     NOT NULL DEFAULT 'MAINTENANCE',
    start_date_time     TIMESTAMP       NOT NULL,
    end_date_time       TIMESTAMP       NOT NULL,
    description         TEXT            DEFAULT NULL,
    is_active           BOOLEAN         NOT NULL DEFAULT TRUE,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_blockout_room (room_id),
    INDEX idx_blockout_lab (laboratory_id),
    INDEX idx_blockout_dates (tenant_id, start_date_time, end_date_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Room and laboratory unavailability blockouts';
