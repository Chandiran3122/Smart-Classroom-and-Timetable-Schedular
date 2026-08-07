-- =========================================================
-- Phase 12 DDL Migration: Enterprise Classroom, Laboratory & Resource Management
-- =========================================================

CREATE TABLE IF NOT EXISTS buildings (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    building_code VARCHAR(50) NOT NULL,
    building_name VARCHAR(150) NOT NULL,
    campus VARCHAR(100) DEFAULT 'Main Campus',
    address TEXT,
    number_of_floors INT DEFAULT 1,
    description TEXT,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME(6),
    deleted_by VARCHAR(36),
    version BIGINT DEFAULT 0,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_buildings_tenant_code UNIQUE (tenant_id, building_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_buildings_tenant ON buildings(tenant_id);

CREATE TABLE IF NOT EXISTS rooms (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    building_id VARCHAR(36) NOT NULL,
    room_code VARCHAR(50) NOT NULL,
    room_number VARCHAR(50) NOT NULL,
    room_name VARCHAR(150),
    floor INT DEFAULT 1,
    room_type VARCHAR(50) NOT NULL DEFAULT 'CLASSROOM',
    department_id VARCHAR(36),
    capacity INT NOT NULL DEFAULT 30,
    current_status VARCHAR(50) DEFAULT 'AVAILABLE',
    is_air_conditioned BOOLEAN DEFAULT FALSE,
    is_smart_classroom BOOLEAN DEFAULT FALSE,
    is_projector_available BOOLEAN DEFAULT FALSE,
    is_whiteboard_available BOOLEAN DEFAULT TRUE,
    is_internet_available BOOLEAN DEFAULT TRUE,
    is_power_backup BOOLEAN DEFAULT TRUE,
    is_accessibility_support BOOLEAN DEFAULT FALSE,
    description TEXT,
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME(6),
    deleted_by VARCHAR(36),
    version BIGINT DEFAULT 0,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_rooms_tenant_code UNIQUE (tenant_id, room_code),
    CONSTRAINT fk_rooms_building FOREIGN KEY (building_id) REFERENCES buildings(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_rooms_tenant_bld ON rooms(tenant_id, building_id);
CREATE INDEX idx_rooms_type ON rooms(room_type);
CREATE INDEX idx_rooms_status ON rooms(current_status);

CREATE TABLE IF NOT EXISTS laboratories (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    laboratory_code VARCHAR(50) NOT NULL,
    laboratory_name VARCHAR(150) NOT NULL,
    laboratory_type VARCHAR(50) NOT NULL,
    department_id VARCHAR(36) NOT NULL,
    building_id VARCHAR(36) NOT NULL,
    room_id VARCHAR(36) NOT NULL,
    capacity INT DEFAULT 30,
    supervisor_faculty_id VARCHAR(36),
    safety_level VARCHAR(50) DEFAULT 'STANDARD',
    operating_hours VARCHAR(100),
    status VARCHAR(50) DEFAULT 'ACTIVE',
    is_deleted BOOLEAN DEFAULT FALSE,
    deleted_at DATETIME(6),
    deleted_by VARCHAR(36),
    version BIGINT DEFAULT 0,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_labs_tenant_code UNIQUE (tenant_id, laboratory_code),
    CONSTRAINT fk_labs_room FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_labs_tenant ON laboratories(tenant_id);

CREATE TABLE IF NOT EXISTS equipments (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    asset_number VARCHAR(50) NOT NULL,
    serial_number VARCHAR(100),
    name VARCHAR(150) NOT NULL,
    category VARCHAR(50) NOT NULL,
    purchase_date DATE,
    warranty_expiry_date DATE,
    last_maintenance_date DATE,
    assigned_room_id VARCHAR(36),
    equipment_status VARCHAR(50) DEFAULT 'OPERATIONAL',
    remarks VARCHAR(255),
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_equip_tenant_asset UNIQUE (tenant_id, asset_number),
    CONSTRAINT fk_equip_room FOREIGN KEY (assigned_room_id) REFERENCES rooms(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_equip_room ON equipments(assigned_room_id);

CREATE TABLE IF NOT EXISTS room_availabilities (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    room_id VARCHAR(36) NOT NULL,
    day_of_week VARCHAR(20) NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    slot_type VARCHAR(50) NOT NULL DEFAULT 'AVAILABLE',
    is_recurring BOOLEAN DEFAULT TRUE,
    remarks VARCHAR(255),
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_ra_room FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_ra_room ON room_availabilities(room_id);

CREATE TABLE IF NOT EXISTS room_maintenances (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    room_id VARCHAR(36) NOT NULL,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    start_time DATETIME(6) NOT NULL,
    end_time DATETIME(6) NOT NULL,
    maintenance_status VARCHAR(50) DEFAULT 'SCHEDULED',
    priority VARCHAR(20) DEFAULT 'NORMAL',
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT fk_rm_room FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_rm_room ON room_maintenances(room_id);

CREATE TABLE IF NOT EXISTS subject_room_requirements (
    id VARCHAR(36) PRIMARY KEY,
    tenant_id VARCHAR(36) NOT NULL,
    subject_id VARCHAR(36) NOT NULL,
    required_room_type VARCHAR(50) NOT NULL DEFAULT 'CLASSROOM',
    requires_laboratory BOOLEAN DEFAULT FALSE,
    required_equipment_category VARCHAR(50),
    min_seating_capacity INT DEFAULT 30,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    created_by VARCHAR(36),
    updated_by VARCHAR(36),
    CONSTRAINT uk_srr_tenant_subj UNIQUE (tenant_id, subject_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX idx_srr_subj ON subject_room_requirements(subject_id);
