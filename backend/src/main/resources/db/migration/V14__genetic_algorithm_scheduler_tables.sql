-- Phase 14.1: AI Genetic Algorithm Scheduler Tables
-- V14__genetic_algorithm_scheduler_tables.sql

-- ============================================================
-- TABLE: ga_schedule_jobs
-- Tracks each AI generation job, its status, and convergence metrics
-- ============================================================
CREATE TABLE IF NOT EXISTS ga_schedule_jobs (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    timetable_id        VARCHAR(36)     NOT NULL,
    job_status          VARCHAR(30)     NOT NULL DEFAULT 'QUEUED',
    population_size     INT             NOT NULL DEFAULT 100,
    max_generations     INT             NOT NULL DEFAULT 500,
    crossover_rate      DECIMAL(5,4)    NOT NULL DEFAULT 0.8000,
    mutation_rate       DECIMAL(5,4)    NOT NULL DEFAULT 0.1000,
    elite_count         INT             NOT NULL DEFAULT 5,
    current_generation  INT             NOT NULL DEFAULT 0,
    best_fitness        DECIMAL(10,6)   DEFAULT NULL,
    hard_violations     INT             DEFAULT NULL,
    soft_penalty        INT             DEFAULT NULL,
    is_converged        BOOLEAN         NOT NULL DEFAULT FALSE,
    started_at          TIMESTAMP       DEFAULT NULL,
    completed_at        TIMESTAMP       DEFAULT NULL,
    error_message       TEXT            DEFAULT NULL,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_ga_jobs_timetable (timetable_id),
    INDEX idx_ga_jobs_tenant_status (tenant_id, job_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI Genetic Algorithm schedule generation job tracking';

-- ============================================================
-- TABLE: ga_generations
-- Tracks per-generation convergence metrics for a job
-- ============================================================
CREATE TABLE IF NOT EXISTS ga_generations (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    job_id              VARCHAR(36)     NOT NULL,
    generation_number   INT             NOT NULL,
    best_fitness        DECIMAL(10,6)   NOT NULL,
    avg_fitness         DECIMAL(10,6)   NOT NULL,
    worst_fitness       DECIMAL(10,6)   NOT NULL,
    hard_violations     INT             NOT NULL DEFAULT 0,
    soft_penalty        INT             NOT NULL DEFAULT 0,
    feasible_count      INT             NOT NULL DEFAULT 0,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_ga_gen_job (job_id),
    UNIQUE KEY uk_ga_gen_job_num (job_id, generation_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Per-generation convergence metrics for GA jobs';

-- ============================================================
-- TABLE: ga_best_chromosomes
-- Stores the best chromosome (complete solution) from a GA job
-- ============================================================
CREATE TABLE IF NOT EXISTS ga_best_chromosomes (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    job_id              VARCHAR(36)     NOT NULL,
    timetable_id        VARCHAR(36)     NOT NULL,
    generation_found    INT             NOT NULL,
    fitness             DECIMAL(10,6)   NOT NULL,
    hard_violations     INT             NOT NULL DEFAULT 0,
    soft_penalty        INT             NOT NULL DEFAULT 0,
    is_feasible         BOOLEAN         NOT NULL DEFAULT FALSE,
    is_selected         BOOLEAN         NOT NULL DEFAULT FALSE,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_ga_chr_job (job_id),
    INDEX idx_ga_chr_timetable (timetable_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Best chromosome solutions from GA optimization runs';

-- ============================================================
-- TABLE: scheduling_config
-- Configurable GA parameters per tenant
-- ============================================================
CREATE TABLE IF NOT EXISTS scheduling_config (
    id                  VARCHAR(36)     NOT NULL PRIMARY KEY,
    tenant_id           VARCHAR(36)     NOT NULL,
    config_key          VARCHAR(100)    NOT NULL,
    config_value        VARCHAR(500)    NOT NULL,
    config_type         VARCHAR(30)     NOT NULL DEFAULT 'STRING',
    description         TEXT            DEFAULT NULL,
    is_active           BOOLEAN         NOT NULL DEFAULT TRUE,
    created_by          VARCHAR(36)     NOT NULL,
    updated_by          VARCHAR(36)     NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_config_tenant_key (tenant_id, config_key)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Configurable scheduling engine parameters per tenant';

-- Default GA config entries
INSERT INTO scheduling_config (id, tenant_id, config_key, config_value, config_type, description, created_by, updated_by)
VALUES
  (UUID(), 'DEFAULT', 'GA_POPULATION_SIZE',   '100',  'INTEGER', 'Number of chromosomes per generation',          'SYSTEM', 'SYSTEM'),
  (UUID(), 'DEFAULT', 'GA_MAX_GENERATIONS',   '500',  'INTEGER', 'Maximum GA evolution generations',              'SYSTEM', 'SYSTEM'),
  (UUID(), 'DEFAULT', 'GA_CROSSOVER_RATE',    '0.80', 'DECIMAL', 'Probability of crossover per parent pair',      'SYSTEM', 'SYSTEM'),
  (UUID(), 'DEFAULT', 'GA_MUTATION_RATE',     '0.10', 'DECIMAL', 'Probability of gene mutation per chromosome',   'SYSTEM', 'SYSTEM'),
  (UUID(), 'DEFAULT', 'GA_ELITE_COUNT',       '5',    'INTEGER', 'Top elite chromosomes preserved each generation','SYSTEM', 'SYSTEM'),
  (UUID(), 'DEFAULT', 'GA_TOURNAMENT_SIZE',   '5',    'INTEGER', 'Tournament selection contestant size',           'SYSTEM', 'SYSTEM'),
  (UUID(), 'DEFAULT', 'GA_CONVERGENCE_DELTA', '0.0001','DECIMAL','Minimum fitness delta to detect convergence',    'SYSTEM', 'SYSTEM');
