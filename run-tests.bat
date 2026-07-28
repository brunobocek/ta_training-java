@echo off
REM Run Pastebin Automation Tests
REM This script builds the project and runs the Selenium WebDriver tests

echo.
echo ======================================
echo   Pastebin Automation Test Runner
echo ======================================
echo.

REM Check if Maven is available
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven or add it to your PATH
    pause
    exit /b 1
)

REM Get to project directory
cd /d "%~dp0"

echo [1] Cleaning previous builds...
call mvn clean -q

echo [2] Installing dependencies...
call mvn install -q -DskipTests

echo [3] Running tests...
call mvn test

echo.
echo ======================================
echo   Test Execution Complete
echo ======================================
echo.

pause
