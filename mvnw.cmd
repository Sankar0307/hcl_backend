@echo off
REM Maven Wrapper for FoodOrder Backend
REM Uses IntelliJ IDEA's bundled Maven 3.9.9

SET "MVN_CMD=C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2024.3.4.1\plugins\maven\lib\maven3\bin\mvn.cmd"

IF NOT EXIST "%MVN_CMD%" (
    echo [ERROR] Maven not found at: %MVN_CMD%
    echo Please install Maven or update the MVN_CMD path in mvnw.cmd
    exit /b 1
)

"%MVN_CMD%" %*
