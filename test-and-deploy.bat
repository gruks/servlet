@echo off
echo ========================================
echo Student Management Portal - Test & Deploy
echo ========================================

REM Set Tomcat path
set TOMCAT_HOME=apache-tomcat-10.1.50

echo Step 1: Testing database connection...
echo Please make sure MySQL is running and database exists.
echo.

REM Build the project
echo Step 2: Building project...
call mvn clean package
if errorlevel 1 (
    echo ERROR: Build failed
    pause
    exit /b 1
)

REM Stop Tomcat if running
echo Step 3: Stopping Tomcat...
call "%TOMCAT_HOME%\bin\shutdown.bat" 2>nul
timeout /t 3 /nobreak >nul

REM Clean old deployment
echo Step 4: Cleaning old deployment...
if exist "%TOMCAT_HOME%\webapps\StudentManagementPortal" (
    rmdir /s /q "%TOMCAT_HOME%\webapps\StudentManagementPortal"
)
if exist "%TOMCAT_HOME%\webapps\StudentManagementPortal.war" (
    del "%TOMCAT_HOME%\webapps\StudentManagementPortal.war"
)

REM Deploy new WAR
echo Step 5: Deploying new WAR file...
copy "target\StudentManagementPortal.war" "%TOMCAT_HOME%\webapps\"

REM Start Tomcat
echo Step 6: Starting Tomcat...
call "%TOMCAT_HOME%\bin\startup.bat"

echo.
echo ========================================
echo Deployment completed!
echo ========================================
echo.
echo Test URLs:
echo 1. Database Test: http://localhost:8080/StudentManagementPortal/testdb
echo 2. Application: http://localhost:8080/StudentManagementPortal/
echo.
echo If you get "Failed to add Student":
echo 1. Check if MySQL is running
echo 2. Verify database credentials in .env file
echo 3. Make sure database 'student_portal_db' exists
echo 4. Check Tomcat logs in apache-tomcat-10.1.50/logs/
echo.
echo ========================================
pause