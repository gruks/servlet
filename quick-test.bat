@echo off
echo ========================================
echo Quick Database Connection Test
echo ========================================

echo Restarting Tomcat...
call apache-tomcat-10.1.50\bin\shutdown.bat 2>nul
timeout /t 3 /nobreak >nul

echo Starting Tomcat...
set CATALINA_HOME=%~dp0apache-tomcat-10.1.50
call "%CATALINA_HOME%\bin\startup.bat"

echo.
echo Waiting for Tomcat to start...
timeout /t 10 /nobreak >nul

echo.
echo ========================================
echo Test URLs:
echo ========================================
echo 1. Database Test: http://localhost:8080/StudentManagementPortal/testdb
echo 2. Main App: http://localhost:8080/StudentManagementPortal/
echo.
echo Check the Tomcat console output for connection details
echo ========================================
pause