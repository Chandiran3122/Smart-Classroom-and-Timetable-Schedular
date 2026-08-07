-- ============================================================
-- Phase 22: Enterprise Notification & Communication Platform
-- ============================================================

-- In-App Notifications + Delivery Records
CREATE TABLE IF NOT EXISTS notifications (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    recipient_id VARCHAR(36) NOT NULL,
    recipient_type VARCHAR(30) NOT NULL,          -- STUDENT, FACULTY, ADMIN
    notification_type VARCHAR(50) NOT NULL,        -- TIMETABLE, ATTENDANCE, LEAVE, ANNOUNCEMENT, REPORT, SYSTEM
    channel VARCHAR(20) NOT NULL,                  -- EMAIL, SMS, PUSH, IN_APP
    title VARCHAR(255) NOT NULL,
    body TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING', -- PENDING, QUEUED, SENT, DELIVERED, FAILED, DEAD_LETTER
    is_read BOOLEAN DEFAULT FALSE,
    priority VARCHAR(10) DEFAULT 'NORMAL',         -- LOW, NORMAL, HIGH, URGENT
    template_id VARCHAR(36),
    metadata_json TEXT,
    scheduled_at TIMESTAMP NULL,
    sent_at TIMESTAMP NULL,
    delivered_at TIMESTAMP NULL,
    retry_count INT DEFAULT 0,
    max_retries INT DEFAULT 3,
    failure_reason VARCHAR(500),
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_notifications_tenant (tenant_id),
    INDEX idx_notifications_recipient (recipient_id),
    INDEX idx_notifications_status (status),
    INDEX idx_notifications_is_read (is_read)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Notification Templates
CREATE TABLE IF NOT EXISTS notification_templates (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    template_name VARCHAR(255) NOT NULL,
    channel VARCHAR(20) NOT NULL,                  -- EMAIL, SMS, PUSH, IN_APP
    category VARCHAR(100) NOT NULL,                -- ATTENDANCE, TIMETABLE, LEAVE, etc.
    subject VARCHAR(500),
    body TEXT NOT NULL,
    placeholders_json TEXT,                        -- JSON array of placeholder names
    version INT DEFAULT 1,
    is_active BOOLEAN DEFAULT TRUE,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_by VARCHAR(36),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_notification_templates_tenant (tenant_id),
    INDEX idx_notification_templates_channel (channel)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Announcements / Broadcast Messages
CREATE TABLE IF NOT EXISTS announcements (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    title VARCHAR(255) NOT NULL,
    body TEXT NOT NULL,
    target_scope VARCHAR(30) NOT NULL,             -- UNIVERSITY, DEPARTMENT, PROGRAM, SECTION, FACULTY_ONLY, STUDENT_ONLY
    scope_id VARCHAR(36),                          -- dept/program/section id when scoped
    priority VARCHAR(10) DEFAULT 'NORMAL',
    is_pinned BOOLEAN DEFAULT FALSE,
    published_by VARCHAR(36) NOT NULL,
    published_at TIMESTAMP NULL,
    expires_at TIMESTAMP NULL,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_announcements_tenant (tenant_id),
    INDEX idx_announcements_scope (target_scope),
    INDEX idx_announcements_pinned (is_pinned)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Notification Preferences per user per channel
CREATE TABLE IF NOT EXISTS notification_preferences (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36) NOT NULL,
    channel VARCHAR(20) NOT NULL,
    is_enabled BOOLEAN DEFAULT TRUE,
    quiet_hours_start TIME NULL,
    quiet_hours_end TIME NULL,
    language_code VARCHAR(10) DEFAULT 'en',
    category_preferences_json TEXT,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_pref_user_channel (user_id, channel),
    INDEX idx_notification_preferences_tenant (tenant_id),
    INDEX idx_notification_preferences_user (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
