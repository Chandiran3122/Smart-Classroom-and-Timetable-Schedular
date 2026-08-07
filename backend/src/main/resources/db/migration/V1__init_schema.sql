-- =============================================================================
-- FLYWAY DATABASE MIGRATION SCRIPT: V1__init_schema.sql
-- PROJECT: AI-Powered Smart Classroom & Timetable Scheduler
-- RDBMS TARGET: MySQL 8.4 Enterprise Edition
-- ENGINE: InnoDB | CHARSET: utf8mb4 | COLLATE: utf8mb4_unicode_ci
-- =============================================================================

SET FOREIGN_KEY_CHECKS = 0;

-- 1. TENANTS TABLE (Multi-Tenant Isolation)
CREATE TABLE IF NOT EXISTS tenants (
    id VARCHAR(36) NOT NULL,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL UNIQUE,
    domain VARCHAR(255) UNIQUE,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    INDEX idx_tenants_code (code),
    INDEX idx_tenants_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. ROLES TABLE
CREATE TABLE IF NOT EXISTS roles (
    id VARCHAR(36) NOT NULL,
    name VARCHAR(50) NOT NULL UNIQUE, -- SUPER_ADMIN, ADMIN, HOD, FACULTY, STUDENT, LAB_ASSISTANT
    description VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. USERS TABLE
CREATE TABLE IF NOT EXISTS users (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    avatar_url VARCHAR(500),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_users_tenant_email (tenant_id, email),
    CONSTRAINT fk_users_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    INDEX idx_users_email (email),
    INDEX idx_users_tenant (tenant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. USER_ROLES MAPPING TABLE
CREATE TABLE IF NOT EXISTS user_roles (
    user_id VARCHAR(36) NOT NULL,
    role_id VARCHAR(36) NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_ur_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_ur_role FOREIGN KEY (role_id) REFERENCES roles (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. DEPARTMENTS TABLE
CREATE TABLE IF NOT EXISTS departments (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    hod_user_id VARCHAR(36),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_depts_tenant_code (tenant_id, code),
    CONSTRAINT fk_depts_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    CONSTRAINT fk_depts_hod FOREIGN KEY (hod_user_id) REFERENCES users (id) ON DELETE SET NULL,
    INDEX idx_depts_tenant (tenant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 6. FACULTY PROFILES TABLE
CREATE TABLE IF NOT EXISTS faculty_profiles (
    id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36) NOT NULL UNIQUE,
    department_id VARCHAR(36) NOT NULL,
    designation VARCHAR(100) NOT NULL,
    max_weekly_hours INT NOT NULL DEFAULT 20,
    preferred_slots_json JSON,
    is_available_for_substitution BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_faculty_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_faculty_dept FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE RESTRICT,
    INDEX idx_faculty_dept (department_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 7. SECTIONS TABLE
CREATE TABLE IF NOT EXISTS sections (
    id VARCHAR(36) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    name VARCHAR(50) NOT NULL, -- e.g. Section A, Section B
    batch_year INT NOT NULL,
    student_count INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_sections_dept FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE CASCADE,
    INDEX idx_sections_dept (department_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 8. STUDENT PROFILES TABLE
CREATE TABLE IF NOT EXISTS student_profiles (
    id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36) NOT NULL UNIQUE,
    department_id VARCHAR(36) NOT NULL,
    section_id VARCHAR(36),
    roll_number VARCHAR(100) NOT NULL,
    batch_year INT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_student_dept_roll (department_id, roll_number),
    CONSTRAINT fk_student_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_student_dept FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE RESTRICT,
    CONSTRAINT fk_student_section FOREIGN KEY (section_id) REFERENCES sections (id) ON DELETE SET NULL,
    INDEX idx_student_section (section_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 9. BUILDINGS TABLE
CREATE TABLE IF NOT EXISTS buildings (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    latitude DECIMAL(10, 8),
    longitude DECIMAL(11, 8),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_buildings_tenant_code (tenant_id, code),
    CONSTRAINT fk_buildings_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 10. ROOMS TABLE
CREATE TABLE IF NOT EXISTS rooms (
    id VARCHAR(36) NOT NULL,
    building_id VARCHAR(36) NOT NULL,
    room_number VARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    room_type VARCHAR(50) NOT NULL DEFAULT 'LECTURE_HALL', -- LECTURE_HALL, LABORATORY, SEMINAR_HALL, AUDITORIUM
    has_projector BOOLEAN NOT NULL DEFAULT TRUE,
    equipment_tags_json JSON,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_rooms_bld_num (building_id, room_number),
    CONSTRAINT fk_rooms_building FOREIGN KEY (building_id) REFERENCES buildings (id) ON DELETE CASCADE,
    INDEX idx_rooms_type (room_type),
    INDEX idx_rooms_building (building_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 11. COURSES TABLE
CREATE TABLE IF NOT EXISTS courses (
    id VARCHAR(36) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    code VARCHAR(50) NOT NULL,
    title VARCHAR(255) NOT NULL,
    credits INT NOT NULL DEFAULT 3,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_courses_dept_code (department_id, code),
    CONSTRAINT fk_courses_dept FOREIGN KEY (department_id) REFERENCES departments (id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 12. SUBJECTS TABLE
CREATE TABLE IF NOT EXISTS subjects (
    id VARCHAR(36) NOT NULL,
    course_id VARCHAR(36) NOT NULL,
    code VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    subject_type VARCHAR(50) NOT NULL DEFAULT 'THEORY', -- THEORY, PRACTICAL, TUTORIAL
    weekly_lecture_hours INT NOT NULL DEFAULT 3,
    weekly_lab_hours INT NOT NULL DEFAULT 0,
    required_room_type VARCHAR(50) NOT NULL DEFAULT 'LECTURE_HALL',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_subjects_course FOREIGN KEY (course_id) REFERENCES courses (id) ON DELETE CASCADE,
    INDEX idx_subjects_course (course_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 13. TIMETABLE MASTERS TABLE
CREATE TABLE IF NOT EXISTS timetable_masters (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    academic_year VARCHAR(20) NOT NULL, -- e.g. 2026-2027
    semester INT NOT NULL,              -- e.g. 1 through 8
    name VARCHAR(255) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'DRAFT', -- DRAFT, PUBLISHED, ARCHIVED
    fitness_score DOUBLE,
    created_by_user_id VARCHAR(36) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_tt_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE RESTRICT,
    CONSTRAINT fk_tt_creator FOREIGN KEY (created_by_user_id) REFERENCES users (id) ON DELETE RESTRICT,
    INDEX idx_tt_tenant_status (tenant_id, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 14. TIMETABLE ENTRIES TABLE (Core Slot Schedule)
CREATE TABLE IF NOT EXISTS timetable_entries (
    id VARCHAR(36) NOT NULL,
    timetable_master_id VARCHAR(36) NOT NULL,
    subject_id VARCHAR(36) NOT NULL,
    faculty_id VARCHAR(36) NOT NULL,
    room_id VARCHAR(36) NOT NULL,
    section_id VARCHAR(36) NOT NULL,
    day_of_week VARCHAR(20) NOT NULL, -- MONDAY through SATURDAY
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_tte_master FOREIGN KEY (timetable_master_id) REFERENCES timetable_masters (id) ON DELETE CASCADE,
    CONSTRAINT fk_tte_subject FOREIGN KEY (subject_id) REFERENCES subjects (id) ON DELETE RESTRICT,
    CONSTRAINT fk_tte_faculty FOREIGN KEY (faculty_id) REFERENCES users (id) ON DELETE RESTRICT,
    CONSTRAINT fk_tte_room FOREIGN KEY (room_id) REFERENCES rooms (id) ON DELETE RESTRICT,
    CONSTRAINT fk_tte_section FOREIGN KEY (section_id) REFERENCES sections (id) ON DELETE RESTRICT,

    -- DB-Level Hard Constraint Unique Index Safeguards:
    UNIQUE KEY uk_room_slot (timetable_master_id, room_id, day_of_week, start_time),
    UNIQUE KEY uk_faculty_slot (timetable_master_id, faculty_id, day_of_week, start_time),
    UNIQUE KEY uk_section_slot (timetable_master_id, section_id, day_of_week, start_time),

    INDEX idx_tte_master (timetable_master_id),
    INDEX idx_tte_faculty_day (faculty_id, day_of_week),
    INDEX idx_tte_section_day (section_id, day_of_week)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 15. LEAVE REQUESTS TABLE
CREATE TABLE IF NOT EXISTS leave_requests (
    id VARCHAR(36) NOT NULL,
    faculty_user_id VARCHAR(36) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    reason VARCHAR(500) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING', -- PENDING, APPROVED, REJECTED
    approved_by_user_id VARCHAR(36),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_lve_faculty FOREIGN KEY (faculty_user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_lve_approver FOREIGN KEY (approved_by_user_id) REFERENCES users (id) ON DELETE SET NULL,
    INDEX idx_lve_faculty (faculty_user_id),
    INDEX idx_lve_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 16. SUBSTITUTION RECORDS TABLE
CREATE TABLE IF NOT EXISTS substitution_records (
    id VARCHAR(36) NOT NULL,
    timetable_entry_id VARCHAR(36) NOT NULL,
    original_faculty_user_id VARCHAR(36) NOT NULL,
    substitute_faculty_user_id VARCHAR(36) NOT NULL,
    leave_request_id VARCHAR(36),
    substitution_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'ASSIGNED', -- ASSIGNED, COMPLETED, CANCELED
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_sub_entry FOREIGN KEY (timetable_entry_id) REFERENCES timetable_entries (id) ON DELETE CASCADE,
    CONSTRAINT fk_sub_orig_fac FOREIGN KEY (original_faculty_user_id) REFERENCES users (id) ON DELETE RESTRICT,
    CONSTRAINT fk_sub_sub_fac FOREIGN KEY (substitute_faculty_user_id) REFERENCES users (id) ON DELETE RESTRICT,
    CONSTRAINT fk_sub_leave FOREIGN KEY (leave_request_id) REFERENCES leave_requests (id) ON DELETE SET NULL,
    INDEX idx_sub_date (substitution_date),
    INDEX idx_sub_sub_fac (substitute_faculty_user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 17. ATTENDANCE SESSIONS TABLE (Dynamic QR Code Generation)
CREATE TABLE IF NOT EXISTS attendance_sessions (
    id VARCHAR(36) NOT NULL,
    timetable_entry_id VARCHAR(36) NOT NULL,
    faculty_user_id VARCHAR(36) NOT NULL,
    session_date DATE NOT NULL,
    qr_secret_token VARCHAR(255) NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_att_entry FOREIGN KEY (timetable_entry_id) REFERENCES timetable_entries (id) ON DELETE CASCADE,
    CONSTRAINT fk_att_fac FOREIGN KEY (faculty_user_id) REFERENCES users (id) ON DELETE RESTRICT,
    INDEX idx_att_token (qr_secret_token),
    INDEX idx_att_entry_date (timetable_entry_id, session_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 18. ATTENDANCE RECORDS TABLE (Student Scans)
CREATE TABLE IF NOT EXISTS attendance_records (
    id VARCHAR(36) NOT NULL,
    attendance_session_id VARCHAR(36) NOT NULL,
    student_user_id VARCHAR(36) NOT NULL,
    scanned_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    device_fingerprint VARCHAR(255),
    latitude DECIMAL(10, 8),
    longitude DECIMAL(11, 8),
    status VARCHAR(30) NOT NULL DEFAULT 'PRESENT', -- PRESENT, LATE, INVALID
    PRIMARY KEY (id),
    UNIQUE KEY uk_att_session_student (attendance_session_id, student_user_id),
    CONSTRAINT fk_rec_session FOREIGN KEY (attendance_session_id) REFERENCES attendance_sessions (id) ON DELETE CASCADE,
    CONSTRAINT fk_rec_student FOREIGN KEY (student_user_id) REFERENCES users (id) ON DELETE CASCADE,
    INDEX idx_rec_student (student_user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 19. NOTIFICATIONS TABLE
CREATE TABLE IF NOT EXISTS notifications (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36) NOT NULL,
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    channel VARCHAR(30) NOT NULL DEFAULT 'WEB', -- WEB, EMAIL, PUSH, SMS
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_notif_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE CASCADE,
    CONSTRAINT fk_notif_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    INDEX idx_notif_user_read (user_id, is_read)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 20. AUDIT LOGS TABLE
CREATE TABLE IF NOT EXISTS audit_logs (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36),
    action VARCHAR(100) NOT NULL, -- CREATE, UPDATE, DELETE, PUBLISH, LEAVE_APPROVE
    entity_name VARCHAR(100) NOT NULL,
    entity_id VARCHAR(36),
    payload_before_json JSON,
    payload_after_json JSON,
    ip_address VARCHAR(50),
    timestamp TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_audit_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE CASCADE,
    INDEX idx_audit_tenant (tenant_id),
    INDEX idx_audit_timestamp (timestamp)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 21. SYSTEM SETTINGS TABLE
CREATE TABLE IF NOT EXISTS system_settings (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    setting_key VARCHAR(100) NOT NULL,
    setting_value TEXT NOT NULL,
    description VARCHAR(255),
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_settings_tenant_key (tenant_id, setting_key),
    CONSTRAINT fk_settings_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

SET FOREIGN_KEY_CHECKS = 1;
