-- Flyway Migration V2: Seed Data for Core Service
-- User and Coupon seed data (Product data moved to product-service)

-- Insert Coupons
INSERT INTO coupons (id, coupon_code, discount_price) VALUES
(1, 'WELCOME100', '100');

-- Insert Admin User (password: admin123 - BCrypt encoded)
INSERT INTO users (id, name, email, password, role) VALUES
(2, 'Admin', 'admin@toystore.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZRGdjGj/n8k6Vs8P6jY2XJfGcZNKS', 'Admin');
