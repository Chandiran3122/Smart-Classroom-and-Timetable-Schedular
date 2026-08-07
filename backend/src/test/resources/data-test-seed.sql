-- Synthetic Test Seed Data for JUnit Integration & Performance Test Environments

INSERT INTO departments (id, tenant_id, code, name, created_at, updated_at) VALUES 
('dept-test-01', 'tenant-test', 'CS', 'Computer Science & Engineering', NOW(), NOW()),
('dept-test-02', 'tenant-test', 'ECE', 'Electronics & Communication', NOW(), NOW());

INSERT INTO rooms (id, tenant_id, building_id, room_code, room_number, room_type, capacity, current_status, is_air_conditioned, is_smart_classroom, is_projector_available, is_whiteboard_available, is_internet_available, is_power_backup, is_accessibility_support) VALUES
('rm-test-101', 'tenant-test', 'bld-test-01', 'LH-101', '101', 'LECTURE_HALL', 120, 'AVAILABLE', true, true, true, true, true, true, true),
('rm-test-102', 'tenant-test', 'bld-test-01', 'LAB-AI', '301', 'COMPUTER_LAB', 45, 'AVAILABLE', true, true, true, true, true, true, true);

INSERT INTO rule_configurations (id, tenant_id, rule_code, rule_name, rule_type, weight, is_enabled, description) VALUES
('rule-test-01', 'tenant-test', 'NO_FACULTY_DOUBLE_BOOKING', 'Zero Faculty Overlap', 'HARD', 100, true, 'Prevent faculty simultaneous assignment'),
('rule-test-02', 'tenant-test', 'NO_ROOM_DOUBLE_BOOKING', 'Zero Room Double Booking', 'HARD', 100, true, 'Prevent room simultaneous assignment');
