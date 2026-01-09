@echo off
echo Starting Tomcat Server...

REM Set CATALINA_HOME to the current Tomcat directory
set CATALINA_HOME=%~dp0apache-tomcat-10.1.50
set CATALINA_BASE=%CATALINA_HOME%

echo CATALINA_HOME: %CATALINA_HOME%
echo JAVA_HOME: %JAVA_HOME%

REM Start Tomcat
call "%CATALINA_HOME%\bin\startup.bat"

echo.
echo Tomcat should be starting...
echo Access your application at: http://localhost:8080/StudentManagementPortal/login.jsp
echo.
echo Press any key to continue...
pause