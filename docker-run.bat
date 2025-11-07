@echo off
echo Starting Hospital Appointment Booking Application with Docker...
echo.

REM Check if Docker is running
docker version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Docker is not running or not installed.
    echo Please install Docker Desktop and start it, then try again.
    pause
    exit /b 1
)

echo Starting application with docker-compose...
docker-compose up --build

if %errorlevel% equ 0 (
    echo.
    echo ✅ Application started successfully!
    echo.
    echo Application is available at: http://localhost:8081
    echo H2 Database Console: http://localhost:8081/h2-console
    echo.
    echo To stop the application, press Ctrl+C
    echo.
) else (
    echo.
    echo ❌ Failed to start application!
    echo Please check the error messages above.
    echo.
)

pause









