@echo off
echo Starting Hospital Appointment Booking System...
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or higher from: https://adoptium.net/
    pause
    exit /b 1
)

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven from: https://maven.apache.org/download.cgi
    echo.
    echo Alternative: You can also run this application using your IDE (IntelliJ IDEA, Eclipse, VS Code)
    pause
    exit /b 1
)

echo Java and Maven are installed. Starting the application...
echo.
echo The application will be available at: http://localhost:8080
echo.
mvn clean spring-boot:run

pause











