-- ============================================================
-- Phase 24: Enterprise Predictive Analytics & Recommendation Engine
-- ============================================================

-- Prediction History Logs
CREATE TABLE IF NOT EXISTS prediction_history (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    target_type VARCHAR(50) NOT NULL,              -- STUDENT_PERFORMANCE, ATTENDANCE, DROPOUT_RISK, WORKLOAD, ROOM_UTILIZATION, ENROLLMENT
    target_id VARCHAR(36) NOT NULL,
    model_id VARCHAR(36),
    prediction_score DOUBLE DEFAULT 0.0,
    risk_level VARCHAR(20) DEFAULT 'LOW',          -- LOW, MEDIUM, HIGH, CRITICAL
    confidence_score DOUBLE DEFAULT 0.0,
    explanation_json TEXT,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_prediction_history_tenant (tenant_id),
    INDEX idx_prediction_history_target (target_type, target_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Recommendation History Logs
CREATE TABLE IF NOT EXISTS recommendation_history (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    recipient_id VARCHAR(36) NOT NULL,
    recipient_type VARCHAR(30) NOT NULL,           -- STUDENT, FACULTY, ADMIN, DEPT_HEAD
    category VARCHAR(50) NOT NULL,                 -- STUDY_PLAN, ATTENDANCE_RECOVERY, WORKLOAD_BALANCING, ROOM_ALLOCATION, INFRASTRUCTURE
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    priority_score DOUBLE DEFAULT 0.0,
    action_plan_json TEXT,
    status VARCHAR(20) DEFAULT 'PROPOSED',         -- PROPOSED, ACCEPTED, REJECTED, COMPLETED
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_recommendation_history_tenant (tenant_id),
    INDEX idx_recommendation_history_recipient (recipient_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ML Model Registry
CREATE TABLE IF NOT EXISTS ml_model_registry (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    model_name VARCHAR(255) NOT NULL,
    target_type VARCHAR(50) NOT NULL,
    model_version INT DEFAULT 1,
    accuracy_score DOUBLE DEFAULT 0.0,
    f1_score DOUBLE DEFAULT 0.0,
    is_active BOOLEAN DEFAULT TRUE,
    metadata_json TEXT,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_by VARCHAR(36),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_ml_model_registry_tenant (tenant_id),
    INDEX idx_ml_model_registry_target (target_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
