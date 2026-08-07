-- Phase 18: Enterprise Student Portal & Academic Self-Service
-- V18__student_portal_tables.sql

-- ============================================================
-- TABLE: announcements
-- Holds institutional announcements directed at target populations
-- ============================================================
CREATE TABLE IF NOT EXISTS announcements (
    id                      VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id               VARCHAR(36)     NOT NULL,
    title                   VARCHAR(255)    NOT NULL,
    content                 TEXT            NOT NULL,
    announcement_type       VARCHAR(50)     NOT NULL, -- UNIVERSITY, DEPARTMENT, FACULTY, CLASS
    target_department_id    VARCHAR(36)     DEFAULT NULL,
    target_program_id       VARCHAR(36)     DEFAULT NULL,
    target_section_id       VARCHAR(36)     DEFAULT NULL,
    faculty_id              VARCHAR(36)     DEFAULT NULL, -- Faculty who published it
    is_pinned               BOOLEAN         NOT NULL DEFAULT FALSE,
    created_by              VARCHAR(36)     NOT NULL,
    updated_by              VARCHAR(36)     NOT NULL,
    created_at              TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Institutional notices and announcements';

-- ============================================================
-- TABLE: announcement_read_status
-- Tracking read logs of announcements by student
-- ============================================================
CREATE TABLE IF NOT EXISTS announcement_read_status (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    announcement_id     VARCHAR(36)     NOT NULL,
    student_id          VARCHAR(36)     NOT NULL,
    read_at             TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_announcement_student (tenant_id, announcement_id, student_id),
    FOREIGN KEY (announcement_id) REFERENCES announcements(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Announcements read status tracking';

-- ============================================================
-- TABLE: academic_calendar
-- Holds academic schedule parameters, deadlines, exams, and holidays
-- ============================================================
CREATE TABLE IF NOT EXISTS academic_calendar (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    title               VARCHAR(255)    NOT NULL,
    event_date          DATE            NOT NULL,
    event_type          VARCHAR(50)     NOT NULL, -- WORKING_DAY, HOLIDAY, EXAMINATION, EVENT, SEMESTER_START, SEMESTER_END, DEADLINE
    description         TEXT            DEFAULT NULL,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Academic calendar events and schedule markers';

-- ============================================================
-- TABLE: learning_resources
-- Course materials, files, lab manuals, and assignments
-- ============================================================
CREATE TABLE IF NOT EXISTS learning_resources (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    subject_id          VARCHAR(36)     NOT NULL,
    title               VARCHAR(255)    NOT NULL,
    description         TEXT            DEFAULT NULL,
    resource_type       VARCHAR(50)     NOT NULL, -- COURSE_MATERIAL, LECTURE_NOTES, LAB_MANUAL, ASSIGNMENT, REFERENCE_MATERIAL
    file_url            VARCHAR(255)    NOT NULL,
    file_name           VARCHAR(255)    NOT NULL,
    file_size_bytes     BIGINT          NOT NULL,
    uploaded_by         VARCHAR(36)     NOT NULL,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Course study learning materials and files';

-- ============================================================
-- TABLE: resource_download_history
-- Tracks file download logs
-- ============================================================
CREATE TABLE IF NOT EXISTS resource_download_history (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    resource_id         VARCHAR(36)     NOT NULL,
    student_id          VARCHAR(36)     NOT NULL,
    downloaded_at       TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (resource_id) REFERENCES learning_resources(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Student resource file downloads history logs';
