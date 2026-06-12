-- ============================================================
-- CRM System Database Setup Script
-- Run this in phpMyAdmin or MySQL CLI before starting the app
-- ============================================================

-- Create the database
CREATE DATABASE IF NOT EXISTS crm_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE crm_db;

-- ============================================================
-- NOTE: Spring Boot with hibernate.ddl-auto=update will auto-
-- create all tables on first run. This script provides the
-- database creation and optional manual verification.
-- ============================================================

-- Verify database was created
SELECT 'crm_db database created successfully!' AS status;

-- After running the Spring Boot app for the first time,
-- you can verify tables were created with:
-- SHOW TABLES;

-- ============================================================
-- DEMO CREDENTIALS (auto-seeded by DataInitializer.java)
-- ============================================================
-- Admin:    admin@crm.com    / admin123
-- Employee: rahul@crm.com    / emp123  (Sales)
-- Employee: priya@crm.com    / emp123  (Support)
-- Employee: amit@crm.com     / emp123  (Marketing)
-- Customer: anita@example.com / cust123
-- Customer: vikram@example.com / cust123
-- Customer: meera@example.com / cust123
-- ============================================================
