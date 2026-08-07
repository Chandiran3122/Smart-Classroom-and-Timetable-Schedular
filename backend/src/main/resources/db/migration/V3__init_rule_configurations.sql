-- =============================================================================
-- FLYWAY DATABASE MIGRATION SCRIPT: V3__init_rule_configurations.sql
-- PROJECT: AI-Powered Smart Classroom & Timetable Scheduler
-- PURPOSE: Schema for configurable Hard/Soft AI scheduling constraints.
-- =============================================================================

CREATE TABLE IF NOT EXISTS rule_configurations (
    id VARCHAR(36) NOT NULL,
    tenant_id VARCHAR(36) NOT NULL,
    rule_code VARCHAR(100) NOT NULL,
    rule_name VARCHAR(255) NOT NULL,
    rule_type VARCHAR(20) NOT NULL DEFAULT 'HARD', -- HARD or SOFT
    weight INT NOT NULL DEFAULT 10,                 -- Weight penalty for soft constraint
    is_enabled BOOLEAN NOT NULL DEFAULT TRUE,
    description VARCHAR(500),
    parameters_json JSON,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_rule_tenant_code (tenant_id, rule_code),
    CONSTRAINT fk_rule_tenant FOREIGN KEY (tenant_id) REFERENCES tenants (id) ON DELETE CASCADE,
    INDEX idx_rule_tenant_enabled (tenant_id, is_enabled)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- SEED DEFAULT SCHEDULING RULES FOR DEMO TENANT
INSERT INTO rule_configurations (id, tenant_id, rule_code, rule_name, rule_type, weight, is_enabled, description) VALUES
('rule-001-fac-overlap', 'tenant-demo-001', 'HARD_FACULTY_NO_OVERLAP', 'Faculty No-Overlap Lock', 'HARD', 100, TRUE, 'Faculty cannot teach multiple classes simultaneously'),
('rule-002-room-overlap', 'tenant-demo-001', 'HARD_ROOM_NO_OVERLAP', 'Room No-Overlap Lock', 'HARD', 100, TRUE, 'Room cannot host multiple classes simultaneously'),
('rule-003-sec-overlap', 'tenant-demo-001', 'HARD_SECTION_NO_OVERLAP', 'Student Section No-Overlap Lock', 'HARD', 100, TRUE, 'Student section cannot attend multiple classes simultaneously'),
('rule-004-room-cap', 'tenant-demo-001', 'HARD_ROOM_CAPACITY', 'Room Capacity Constraint', 'HARD', 100, TRUE, 'Assigned room capacity must equal or exceed student section count'),
('rule-005-lab-spec', 'tenant-demo-001', 'HARD_LAB_SPECIALIZATION', 'Lab Equipment Specialization', 'HARD', 100, TRUE, 'Practical lab subjects must be hosted in laboratory rooms'),
('rule-006-fac-max-hrs', 'tenant-demo-001', 'SOFT_FACULTY_MAX_HOURS', 'Faculty Daily Max Teaching Limit', 'SOFT', 10, TRUE, 'Limit faculty daily teaching hours to max 4 hours/day'),
('rule-007-fac-gap-min', 'tenant-demo-001', 'SOFT_FACULTY_GAP_MINIMIZATION', 'Faculty Gap Minimization', 'SOFT', 5, TRUE, 'Avoid isolated 1-hour gaps in faculty daily schedules')
ON DUPLICATE KEY UPDATE rule_name=VALUES(rule_name);
