-- ============================================================
-- Phase 21: Enterprise Reporting & Export Platform
-- Creates tables for report archives, templates, and schedules
-- ============================================================

-- Report Archive: stores generated report metadata + data blob
CREATE TABLE IF NOT EXISTS report_archive (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    report_name VARCHAR(255) NOT NULL,
    report_type VARCHAR(100) NOT NULL,
    export_format VARCHAR(20) NOT NULL,
    filters_json TEXT,
    generated_by VARCHAR(36) NOT NULL,
    file_size_bytes BIGINT DEFAULT 0,
    report_data LONGBLOB,
    report_version INT DEFAULT 1,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_report_archive_tenant (tenant_id),
    INDEX idx_report_archive_type (report_type),
    INDEX idx_report_archive_generated_by (generated_by)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Report Templates: custom or default branding templates
CREATE TABLE IF NOT EXISTS report_templates (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    template_name VARCHAR(255) NOT NULL,
    report_type VARCHAR(100) NOT NULL,
    header_text VARCHAR(500),
    footer_text VARCHAR(500),
    logo_url VARCHAR(500),
    watermark_text VARCHAR(255),
    is_default BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_by VARCHAR(36),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_report_templates_tenant (tenant_id),
    INDEX idx_report_templates_type (report_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Scheduled Reports: recurring report generation configurations
CREATE TABLE IF NOT EXISTS scheduled_reports (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    report_name VARCHAR(255) NOT NULL,
    report_type VARCHAR(100) NOT NULL,
    export_format VARCHAR(20) NOT NULL,
    cron_expression VARCHAR(100) NOT NULL,
    filters_json TEXT,
    recipients_json TEXT,
    last_run_at TIMESTAMP NULL,
    next_run_at TIMESTAMP NULL,
    is_active BOOLEAN DEFAULT TRUE,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_by VARCHAR(36),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_scheduled_reports_tenant (tenant_id),
    INDEX idx_scheduled_reports_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
