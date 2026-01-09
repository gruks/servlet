# Student Management Portal

A complete Java web application demonstrating CRUD operations using Java Servlets, JDBC, and MySQL. This project implements session-based authentication and follows MVC architecture.

## Features

- **User Authentication**: Secure login/logout with session management
- **Student CRUD Operations**: Create, Read, Update, Delete student records
- **Security**: SQL injection prevention using PreparedStatements
- **MVC Architecture**: Clean separation of concerns
- **Responsive UI**: Modern CSS styling for all pages

## Technology Stack

- **Backend**: Java, Servlets, JDBC
- **Frontend**: JSP, HTML, CSS
- **Database**: MySQL
- **Server**: Apache Tomcat
- **Build Tool**: Maven

## Project Structure

```
StudentManagementPortal/
├── src/main/java/com/studentportal/
│   ├── model/
│   │   ├── User.java
│   │   └── Student.java
│   ├── dao/
│   │   ├── UserDAO.java
│   │   └── StudentDAO.java
│   ├── util/
│   │   └── DBConnection.java
│   ├── servlet/
│   │   ├── LoginServlet.java
│   │   ├── LogoutServlet.java
│   │   ├── AddStudentServlet.java
│   │   ├── ViewStudentsServlet.java
│   │   ├── UpdateStudentServlet.java
│   │   └── DeleteStudentServlet.java
│   └── filter/
│       └── AuthenticationFilter.java
├── src/main/webapp/
│   ├── login.jsp
│   ├── dashboard.jsp
│   ├── addStudent.jsp
│   ├── viewStudents.jsp
│   └── updateStudent.jsp
├── sql/
│   └── schema.sql
└── pom.xml
```

## Setup Instructions

### 1. Install MySQL

**Windows:**
- Download MySQL Installer from https://dev.mysql.com/downloads/installer/
- Run installer and choose "Developer Default"
- Set root password during installation

**Mac:**
- Download MySQL DMG from https://dev.mysql.com/downloads/mysql/
- Install and set root password

**Linux (Ubuntu/Debian):**
```bash
sudo apt update
sudo apt install mysql-server
sudo mysql_secure_installation
```

### 2. Create Database

1. Open MySQL Command Line or MySQL Workbench
2. Login with root user:
   ```bash
   mysql -u root -p
   ```
3. Execute the SQL script:
   ```sql
   source sql/schema.sql
   ```
4. Verify tables created:
   ```sql
   USE student_portal_db;
   SHOW TABLES;
   SELECT * FROM users;
   ```

### 3. Configure Database Connection

Update `src/main/java/com/studentportal/util/DBConnection.java`:
```java
private static final String PASSWORD = "your_actual_mysql_password";
```

### 4. Install Apache Tomcat

1. Download Tomcat 10.x from https://tomcat.apache.org/download-10.cgi
2. Extract to desired location (e.g., `C:\apache-tomcat-10.1.x`)
3. Set `CATALINA_HOME` environment variable

### 5. Build and Deploy

**Using Maven:**
```bash
mvn clean compile
mvn package
```

**Deploy to Tomcat:**
1. Copy the generated WAR file from `target/` to Tomcat's `webapps/` folder
2. Start Tomcat: `bin/startup.sh` (Linux/Mac) or `bin/startup.bat` (Windows)

### 6. Access Application

Open browser and navigate to:
```
http://localhost:8080/StudentManagementPortal/login.jsp
```

**Demo Credentials:**
- Username: `admin`
- Password: `admin123`

## Usage

1. **Login**: Use demo credentials to access the system
2. **Dashboard**: Navigate between different sections
3. **Add Student**: Register new students with name, email, and course
4. **View Students**: See all registered students in a table format
5. **Update Student**: Edit existing student information
6. **Delete Student**: Remove students from the system
7. **Logout**: Securely end your session

## Security Features

- **Session-based Authentication**: Protects all CRUD operations
- **Authentication Filter**: Automatically redirects unauthorized users
- **SQL Injection Prevention**: All queries use PreparedStatements
- **Input Validation**: Client-side and server-side validation

## Common Issues & Solutions

**Error: ClassNotFoundException: com.mysql.cj.jdbc.Driver**
- Solution: Add MySQL JDBC driver to classpath or use Maven dependency

**Error: Access denied for user 'root'@'localhost'**
- Solution: Update password in DBConnection.java or reset MySQL root password

**Error: Unknown database 'student_portal_db'**
- Solution: Run schema.sql to create database and tables

**Error: 404 - Servlet not found**
- Solution: Check @WebServlet annotations and restart Tomcat

## Interview Talking Points

### Project Overview
"I developed a Student Management Portal, a full-stack Java web application demonstrating CRUD operations using Java Servlets, JDBC, and MySQL. The application implements session-based authentication and follows MVC architecture."

### Key Technical Features
- **MVC Architecture**: Clean separation with Servlets as Controllers, DAO as Model, JSP as Views
- **Security**: Session management and PreparedStatements for SQL injection prevention
- **Database Design**: Normalized tables with proper relationships and constraints
- **Error Handling**: Comprehensive exception handling and user feedback

### Technologies Demonstrated
- Java Servlets for HTTP request handling
- JDBC for database connectivity
- JSP for dynamic web pages
- MySQL for data persistence
- Maven for dependency management

## License

This project is created for educational purposes and interview demonstrations.