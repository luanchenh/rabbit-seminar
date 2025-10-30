@echo off
echo ========================================
echo Spring Boot RabbitMQ Demo Setup
echo ========================================

echo.
echo Step 1: Checking if Docker is available...
docker --version >nul 2>&1
if errorlevel 1 (
    echo Docker is not installed or not available in PATH
    echo Please install Docker Desktop or use manual RabbitMQ installation
    echo See README.md for installation instructions
    pause
    exit /b 1
)

echo Docker is available!
echo.

echo Step 2: Starting RabbitMQ server with Docker Compose...
docker-compose up -d
if errorlevel 1 (
    echo Failed to start RabbitMQ server
    pause
    exit /b 1
)

echo.
echo Step 3: Waiting for RabbitMQ to be ready...
timeout /t 15 /nobreak > nul

echo.
echo Step 4: Starting Spring Boot application...
.\mvnw.cmd spring-boot:run

echo.
echo Application stopped. Press any key to exit...
pause