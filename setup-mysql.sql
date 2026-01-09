-- MySQL Setup Script for Student Management Portal
-- Run this script as MySQL root user

-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS student_portal_db;

-- Use the database
USE student_portal_db;

-- Create or update root user permissions (if needed)
-- Note: This might not be necessary if root already has access
-- ALTER USER 'root'@'localhost' IDENTIFIED BY '@estheticSQL1';
-- GRANT ALL PRIVILEGES ON student_portal_db.* TO 'root'@'localhost';

-- Alternative: Create a specific user for the application
CREATE USER IF NOT EXISTS 'student_app'@root IDENTIFIED BY '@estheticSQL1';
GRANT ALL PRIVILEGES ON student_portal_db.* TO 'student_app'@'localhost';

-- Create students table
CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    course VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT IGNORE INTO students (name, email, course) VALUES 
('John Doe', 'john.doe@example.com', 'Computer Science'),
('Jane Smith', 'jane.smith@example.com', 'Information Technology'),
('Michael Brown', 'michael.brown@example.com', 'Electronics');

-- Flush privileges to ensure changes take effect
FLUSH PRIVILEGES;

-- Show current user and database info
SELECT USER() as current_user;
SELECT DATABASE() as current_database;
SHOW TABLES;
SELECT COUNT(*) as student_count FROM students;