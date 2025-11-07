@echo off
echo Installing Maven for Hospital Appointment Booking System...
echo.

REM Create directory for Maven
if not exist "C:\apache-maven-3.9.6" (
    echo Creating Maven directory...
    mkdir C:\apache-maven-3.9.6
)

REM Download Maven
echo Downloading Maven 3.9.6...
powershell -Command "Invoke-WebRequest -Uri 'https://dlcdn.apache.org/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip' -OutFile 'apache-maven-3.9.6-bin.zip'"

REM Extract Maven
echo Extracting Maven...
powershell -Command "Expand-Archive -Path 'apache-maven-3.9.6-bin.zip' -DestinationPath 'C:\' -Force"

REM Add to PATH for current session
echo Adding Maven to PATH...
set PATH=%PATH%;C:\apache-maven-3.9.6\bin

REM Verify installation
echo Verifying Maven installation...
mvn -version

echo.
echo Maven installation complete!
echo.
echo To make this permanent, add C:\apache-maven-3.9.6\bin to your system PATH
echo.
echo Now you can run: mvn spring-boot:run
echo.
pause











