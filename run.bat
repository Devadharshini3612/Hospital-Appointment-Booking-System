@echo off
echo Starting Hospital Appointment Booking System...
echo.
echo Make sure you have:
echo 1. Java 17 or higher installed
echo 2. Maven installed
echo 3. Configured email settings in application.properties
echo.
echo Press any key to continue...
pause >nul
echo.
echo Building and running the application...
mvn clean spring-boot:run
pause











