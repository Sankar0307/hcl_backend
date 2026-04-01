@echo off
echo ================================================
echo   FoodOrder - Backend Startup Script
echo ================================================
echo.

REM Add Maven to PATH using IntelliJ's bundled Maven
SET MVN_PATH=C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2024.3.4.1\plugins\maven\lib\maven3\bin
SET PATH=%MVN_PATH%;%PATH%

echo [1/2] Checking Maven...
mvn -version
echo.

echo [2/2] Starting Spring Boot backend on port 8080...
echo       API: http://localhost:8080/api
echo.
echo IMPORTANT: Make sure MySQL is running and database
echo            credentials are set in application.properties
echo.

.\mvnw.cmd spring-boot:run

pause
