-- =============================================================================
-- FLYWAY DATABASE MIGRATION SCRIPT: V2__seed_master_data.sql
-- PROJECT: AI-Powered Smart Classroom & Timetable Scheduler
-- PURPOSE: Populates default security roles, permissions, demo tenant, and initial administrative seed data.
-- =============================================================================

-- 1. SEED DEFAULT ROLES
INSERT INTO roles (id, name, description) VALUES
('role-001-super-admin', 'SUPER_ADMIN', 'Super Administrator with global platform permissions'),
('role-002-admin', 'ADMIN', 'Academic Office Administrator'),
('role-003-hod', 'HOD', 'Head of Department'),
('role-004-faculty', 'FACULTY', 'Teaching Faculty / Instructor'),
('role-005-student', 'STUDENT', 'Enrolled Student'),
('role-006-lab-assistant', 'LAB_ASSISTANT', 'Laboratory Assistant / Technician')
ON DUPLICATE KEY UPDATE description=VALUES(description);

-- 2. SEED DEMO TENANT
INSERT INTO tenants (id, name, code, domain, status) VALUES
('tenant-demo-001', 'Demo Smart University', 'DEMO_UNIV', 'demo.smartuniv.edu', 'ACTIVE')
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- 3. SEED DEFAULT DEMO ADMIN USER (Password: ram@12345)
-- BCrypt Hash for 'ram@12345': $2a$10$8.UnVuG9HHgffUDAlk8qfOUVGkqRzgVym507dGY12g1T8gQ/gO1e.
INSERT INTO users (id, tenant_id, email, password_hash, first_name, last_name, phone, is_active) VALUES
('user-admin-001', 'tenant-demo-001', 'admin@smartuniv.edu', '$2a$10$8.UnVuG9HHgffUDAlk8qfOUVGkqRzgVym507dGY12g1T8gQ/gO1e.', 'System', 'Admin', '+1234567890', TRUE)
ON DUPLICATE KEY UPDATE first_name=VALUES(first_name);

-- 4. ASSIGN ADMIN ROLE
INSERT INTO user_roles (user_id, role_id) VALUES
('user-admin-001', 'role-002-admin')
ON DUPLICATE KEY UPDATE role_id=VALUES(role_id);

-- 5. SEED DEMO DEPARTMENT
INSERT INTO departments (id, tenant_id, code, name, hod_user_id) VALUES
('dept-cse-001', 'tenant-demo-001', 'CSE', 'Computer Science & Engineering', 'user-admin-001')
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- 6. SEED DEMO BUILDING & ROOMS
INSERT INTO buildings (id, tenant_id, code, name, latitude, longitude) VALUES
('bld-msb-001', 'tenant-demo-001', 'MSB', 'Main Science Block', 12.97159870, 77.59456270)
ON DUPLICATE KEY UPDATE name=VALUES(name);

INSERT INTO rooms (id, building_id, room_number, capacity, room_type, has_projector, is_active) VALUES
('room-lh101-001', 'bld-msb-001', 'LH-101', 60, 'LECTURE_HALL', TRUE, TRUE),
('room-lab201-001', 'bld-msb-001', 'LAB-201', 30, 'LABORATORY', TRUE, TRUE)
ON DUPLICATE KEY UPDATE capacity=VALUES(capacity);
