# MySQL Setup Guide for Student Management Portal

## Problem: Access denied for user 'HP'@'localhost'

This error occurs when MySQL is using the wrong username or the user doesn't have proper permissions.

## Solution Steps:

### Step 1: Check MySQL Service
```cmd
# Check if MySQL is running
net start | findstr MySQL

# If not running, start it
net start MySQL80  # or your MySQL service name
```

### Step 2: Connect to MySQL as root
```cmd
mysql -u root -p
# Enter your MySQL root password when prompted
```

### Step 3: Run the setup script
```sql
-- In MySQL command line, run:
source setup-mysql.sql;
```

### Step 4: Alternative - Manual Setup
If the script doesn't work, run these commands manually:

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS student_portal_db;
USE student_portal_db;

-- Create application user
CREATE USER IF NOT EXISTS 'student_app'@'localhost' IDENTIFIED BY '@estheticSQL1';
GRANT ALL PRIVILEGES ON student_portal_db.* TO 'student_app'@'localhost';

-- Create table
CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    course VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Add sample data
INSERT INTO students (name, email, course) VALUES 
('John Doe', 'john.doe@example.com', 'Computer Science'),
('Jane Smith', 'jane.smith@example.com', 'Information Technology');

FLUSH PRIVILEGES;
```

### Step 5: Update .env file
Choose one of these configurations:

**Option A: Use root user (.env.root)**
```
URL=jdbc:mysql://localhost:3306/student_portal_db
USERNAME=root
PASSWORD=your_root_password
```

**Option B: Use dedicated app user (.env.app)**
```
URL=jdbc:mysql://localhost:3306/student_portal_db
USERNAME=student_app
PASSWORD=@estheticSQL1
```

Copy your chosen configuration to `.env` file.

### Step 6: Test the connection
1. Restart Tomcat
2. Visit: http://localhost:8080/StudentManagementPortal/testdb
3. Check if database connection works

## Common Issues:

1. **MySQL not installed**: Download from https://dev.mysql.com/downloads/mysql/
2. **Wrong password**: Update password in .env file
3. **Port 3306 blocked**: Check firewall settings
4. **MySQL service not running**: Start MySQL service

## Verification Commands:
```sql
-- Check current user
SELECT USER();

-- Check databases
SHOW DATABASES;

-- Check tables
USE student_portal_db;
SHOW TABLES;

-- Check data
SELECT * FROM students;
```