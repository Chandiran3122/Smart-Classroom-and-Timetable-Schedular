-- ============================================================
-- Phase 23: Enterprise AI Assistant & Intelligent Copilot
-- ============================================================

-- AI Conversations / Session Metadata
CREATE TABLE IF NOT EXISTS ai_conversations (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36) NOT NULL,
    role_scope VARCHAR(30) NOT NULL,              -- STUDENT, FACULTY, ADMIN, DEPT_HEAD, ACADEMIC_OFFICE
    title VARCHAR(255) NOT NULL,
    provider_name VARCHAR(50) NOT NULL DEFAULT 'MOCK',
    total_prompt_tokens INT DEFAULT 0,
    total_completion_tokens INT DEFAULT 0,
    status VARCHAR(20) DEFAULT 'ACTIVE',          -- ACTIVE, ARCHIVED, EXPIRED
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_ai_conversations_tenant (tenant_id),
    INDEX idx_ai_conversations_user (user_id),
    INDEX idx_ai_conversations_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- AI Messages History
CREATE TABLE IF NOT EXISTS ai_messages (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    conversation_id VARCHAR(36) NOT NULL,
    sender_type VARCHAR(20) NOT NULL,             -- USER, ASSISTANT, SYSTEM, TOOL
    content TEXT NOT NULL,
    prompt_tokens INT DEFAULT 0,
    completion_tokens INT DEFAULT 0,
    tool_calls_json TEXT,                         -- JSON string of tool execution details
    latency_ms BIGINT DEFAULT 0,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_ai_messages_conversation (conversation_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- AI Prompt Templates
CREATE TABLE IF NOT EXISTS ai_prompt_templates (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    template_name VARCHAR(255) NOT NULL,
    role_scope VARCHAR(30) NOT NULL,              -- STUDENT, FACULTY, ADMIN, etc.
    template_body TEXT NOT NULL,
    placeholders_json TEXT,
    prompt_version INT DEFAULT 1,
    is_active BOOLEAN DEFAULT TRUE,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_by VARCHAR(36),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_ai_prompt_templates_tenant (tenant_id),
    INDEX idx_ai_prompt_templates_role (role_scope)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- AI Token Usage Tracking
CREATE TABLE IF NOT EXISTS ai_token_usage (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    user_id VARCHAR(36) NOT NULL,
    provider_name VARCHAR(50) NOT NULL,
    prompt_tokens INT DEFAULT 0,
    completion_tokens INT DEFAULT 0,
    estimated_cost_usd DOUBLE DEFAULT 0.0,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_ai_token_usage_tenant (tenant_id),
    INDEX idx_ai_token_usage_user (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
