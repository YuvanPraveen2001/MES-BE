INSERT INTO departments (department_code, department_name, description) VALUES
('PROD', 'Production', 'Manufacturing Production Department'),
('QUAL', 'Quality', 'Quality Assurance and Control'),
('MAINT', 'Maintenance', 'Equipment Maintenance'),
('PLAN', 'Planning', 'Production Planning and Scheduling'),
('WHSE', 'Warehouse', 'Inventory and Logistics'),
('ENG', 'Engineering', 'Process Engineering'),
('ADMIN', 'Administration', 'Office and Management');

INSERT INTO roles (role_code, role_name, description) VALUES
('SUPER_ADMIN', 'Super Administrator', 'Full system access'),
('ADMIN', 'Administrator', 'Administrative access'),
('USER', 'Standard User', 'Standard access');

-- Default Super Admin: username: superadmin, password: Admin@123
INSERT INTO users (employee_code, username, password, first_name, last_name, email, active, created_at, created_by) VALUES
('EMP001', 'superadmin', '$2a$10$X86G9D8rLpT6r5kR5/Kq/.fXl6zV7W6X7Z7W6X7Z7W6X7Z7W6X7Z7', 'Super', 'Admin', 'admin@mes.com', TRUE, CURRENT_TIMESTAMP, 'SYSTEM');

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r WHERE u.username = 'superadmin' AND r.role_code = 'SUPER_ADMIN';
