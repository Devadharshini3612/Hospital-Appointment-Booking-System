@echo off
echo Starting Hospital Appointment Booking System...
echo.

REM Set JAVA_HOME
set JAVA_HOME=C:\Program Files\Java\jdk-21

REM Set PATH to include JAVA_HOME
set PATH=%JAVA_HOME%;%PATH%

echo JAVA_HOME set to: %JAVA_HOME%
echo.

REM Run the application
echo Starting the application...
echo The application will be available at: http://localhost:8081
echo.
echo Press Ctrl+C to stop the application
echo.

.\mvnw.cmd spring-boot:run

pause
