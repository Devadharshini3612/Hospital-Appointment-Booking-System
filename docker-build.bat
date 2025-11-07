@echo off
echo Building Hospital Appointment Booking Application with Docker...
echo.

REM Check if Docker is running
docker version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Docker is not running or not installed.
    echo Please install Docker Desktop and start it, then try again.
    pause
    exit /b 1
)

echo Building Docker image...
docker build -t hospital-appointment-booking:latest .

if %errorlevel% equ 0 (
    echo.
    echo ✅ Docker image built successfully!
    echo.
    echo To run the application:
    echo   docker run -p 8081:8081 hospital-appointment-booking:latest
    echo.
    echo Or use docker-compose:
    echo   docker-compose up
    echo.
) else (
    echo.
    echo ❌ Docker build failed!
    echo Please check the error messages above.
    echo.
)

pause









