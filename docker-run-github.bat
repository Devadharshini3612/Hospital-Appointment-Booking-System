@echo off
echo Building and running Hospital Appointment Booking System with Docker...
echo.

REM Build the Docker image
echo Building Docker image...
docker build -t hospital-appointment-booking .

if %ERRORLEVEL% neq 0 (
    echo Error building Docker image!
    pause
    exit /b 1
)

echo.
echo Docker image built successfully!
echo.

REM Stop and remove existing container if it exists
echo Stopping existing container...
docker stop hospital-appointment-booking 2>nul
docker rm hospital-appointment-booking 2>nul

REM Run the Docker container
echo Starting Hospital Appointment Booking System...
echo The application will be available at: http://localhost:8081
echo.
echo Press Ctrl+C to stop the application
echo.

docker run -d --name hospital-appointment-booking -p 8081:8081 hospital-appointment-booking

if %ERRORLEVEL% neq 0 (
    echo Error running Docker container!
    pause
    exit /b 1
)

echo.
echo Application started successfully!
echo.
echo To view logs: docker logs hospital-appointment-booking
echo To stop: docker stop hospital-appointment-booking
echo To remove: docker rm hospital-appointment-booking
echo.

pause
