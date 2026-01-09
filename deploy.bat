@echo off
echo ========================================
echo Student Management Portal Deployment
echo ========================================

REM Set your Tomcat installation path here
set TOMCAT_HOME=apache-tomcat-10.1.50

REM Check if Tomcat directory exists
if not exist "%TOMCAT_HOME%" (
    echo ERROR: Tomcat directory not found at %TOMCAT_HOME%
    echo Please update TOMCAT_HOME variable in this script
    pause
    exit /b 1
)

REM Build the project
echo Building project...
call mvn clean package
if errorlevel 1 (
    echo ERROR: Build failed
    pause
    exit /b 1
)

REM Check if WAR file exists
if not exist "target\StudentManagementPortal.war" (
    echo ERROR: WAR file not found
    pause
    exit /b 1
)

REM Stop Tomcat (optional)
echo Stopping Tomcat...
call "%TOMCAT_HOME%\bin\shutdown.bat"
timeout /t 5 /nobreak >nul

REM Remove old deployment
if exist "%TOMCAT_HOME%\webapps\StudentManagementPortal" (
    echo Removing old deployment...
    rmdir /s /q "%TOMCAT_HOME%\webapps\StudentManagementPortal"
)
if exist "%TOMCAT_HOME%\webapps\StudentManagementPortal.war" (
    del "%TOMCAT_HOME%\webapps\StudentManagementPortal.war"
)

REM Copy new WAR file
echo Deploying WAR file...
copy "target\StudentManagementPortal.war" "%TOMCAT_HOME%\webapps\"
if errorlevel 1 (
    echo ERROR: Failed to copy WAR file
    pause
    exit /b 1
)

REM Start Tomcat
echo Starting Tomcat...
call "%TOMCAT_HOME%\bin\startup.bat"

echo ========================================
echo Deployment completed successfully!
echo ========================================
echo Access your application at:
echo http://localhost:8080/StudentManagementPortal/login.jsp
echo.
echo Demo credentials:
echo Username: admin
echo Password: admin123
echo ========================================
pause