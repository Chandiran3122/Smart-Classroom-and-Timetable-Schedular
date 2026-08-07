-- Phase 17: Enterprise Attendance Management & QR Attendance
-- V17__attendance_management_tables.sql

-- ============================================================
-- TABLE: room_geofences
-- Maps rooms to GPS coordinates and allows check-in radius bounds
-- ============================================================
CREATE TABLE IF NOT EXISTS room_geofences (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    room_id             VARCHAR(36)     NOT NULL UNIQUE,
    latitude            DOUBLE          NOT NULL,
    longitude           DOUBLE          NOT NULL,
    radius_meters       DOUBLE          NOT NULL DEFAULT 20.0,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='GPS coordinate geofences for classrooms';

-- ============================================================
-- TABLE: student_registered_devices
-- Associates student IDs with device fingerprints to prevent proxy check-ins
-- ============================================================
CREATE TABLE IF NOT EXISTS student_registered_devices (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    student_id          VARCHAR(36)     NOT NULL,
    device_fingerprint  VARCHAR(255)    NOT NULL,
    device_model        VARCHAR(100)    DEFAULT NULL,
    is_active           BOOLEAN         NOT NULL DEFAULT TRUE,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_student_device (tenant_id, student_id, device_fingerprint)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Registered mobile/web devices for students';

-- ============================================================
-- TABLE: attendance_records
-- Main table for student and faculty check-ins and attendance tracking
-- ============================================================
CREATE TABLE IF NOT EXISTS attendance_records (
    id                      VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id               VARCHAR(36)     NOT NULL,
    academic_year_id        VARCHAR(36)     NOT NULL,
    semester_id             VARCHAR(36)     NOT NULL,
    department_id           VARCHAR(36)     NOT NULL,
    program_id              VARCHAR(36)     NOT NULL,
    section_id              VARCHAR(36)     NOT NULL,
    batch_id                VARCHAR(36)     DEFAULT NULL,
    student_id              VARCHAR(36)     DEFAULT NULL, -- NULL for faculty session check-in
    faculty_id              VARCHAR(36)     DEFAULT NULL, -- NULL for student check-in
    subject_id              VARCHAR(36)     NOT NULL,
    room_id                 VARCHAR(36)     NOT NULL,
    timetable_entry_id      VARCHAR(36)     NOT NULL,
    attendance_type         VARCHAR(30)     NOT NULL, -- STUDENT, FACULTY
    attendance_status       VARCHAR(30)     NOT NULL, -- PRESENT, ABSENT, LATE, EXCUSED, MEDICAL_LEAVE, ON_DUTY, HOLIDAY, CANCELLED
    marked_by               VARCHAR(36)     NOT NULL,
    marked_time             TIMESTAMP       NOT NULL,
    attendance_source       VARCHAR(30)     NOT NULL, -- QR, MANUAL, SYSTEM
    device_fingerprint      VARCHAR(255)    DEFAULT NULL,
    browser_fingerprint     VARCHAR(255)    DEFAULT NULL,
    latitude                DOUBLE          DEFAULT NULL,
    longitude               DOUBLE          DEFAULT NULL,
    remarks                 TEXT            DEFAULT NULL,
    is_deleted              BOOLEAN         NOT NULL DEFAULT FALSE,
    created_at              TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_att_student (student_id),
    INDEX idx_att_faculty (faculty_id),
    INDEX idx_att_timetable (timetable_entry_id),
    INDEX idx_att_marked_time (marked_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Attendance check-in records for students and faculty';

-- ============================================================
-- TABLE: attendance_corrections
-- Handles student attendance correction request workflows
-- ============================================================
CREATE TABLE IF NOT EXISTS attendance_corrections (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    attendance_id       VARCHAR(36)     NOT NULL,
    requested_status    VARCHAR(30)     NOT NULL,
    reason              TEXT            NOT NULL,
    status              VARCHAR(30)     NOT NULL, -- PENDING_FACULTY, PENDING_HOD, APPROVED, REJECTED
    faculty_comments    TEXT            DEFAULT NULL,
    hod_comments        TEXT            DEFAULT NULL,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (attendance_id) REFERENCES attendance_records(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Attendance correction request workflows';
