@echo off
REM Download JUnit Libraries Script
REM This script downloads required JUnit and Hamcrest JAR files

setlocal enabledelayedexpansion

set PROJECT_ROOT=%~dp0
set LIB_DIR=%PROJECT_ROOT%lib

echo ========================================
echo JUnit Libraries Download
echo ========================================
echo.

REM Create lib directory if it doesn't exist
if not exist "%LIB_DIR%" (
    echo Creating lib directory...
    mkdir "%LIB_DIR%"
    echo lib directory created.
    echo.
)

REM Check if PowerShell is available
where powershell >nul 2>&1
if errorlevel 1 (
    echo PowerShell not found. Please download JAR files manually:
    echo.
    echo 1. JUnit 4.13.2:
    echo    https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar
    echo    Save to: %LIB_DIR%\junit-4.13.2.jar
    echo.
    echo 2. Hamcrest Core 1.3:
    echo    https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar
    echo    Save to: %LIB_DIR%\hamcrest-core-1.3.jar
    echo.
    echo Refer to JUNIT_SETUP.md for detailed instructions.
    pause
    exit /b 1
)

echo Downloading JUnit and Hamcrest libraries...
echo.

REM Download JUnit
echo [1/2] Downloading JUnit 4.13.2...
powershell -Command "(New-Object System.Net.ServicePointManager).SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; (New-Object System.Net.WebClient).DownloadFile('https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar', '%LIB_DIR%\junit-4.13.2.jar')"
if errorlevel 1 (
    echo Failed to download JUnit!
    pause
    exit /b 1
)
echo JUnit downloaded successfully.
echo.

REM Download Hamcrest
echo [2/2] Downloading Hamcrest Core 1.3...
powershell -Command "(New-Object System.Net.ServicePointManager).SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; (New-Object System.Net.WebClient).DownloadFile('https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar', '%LIB_DIR%\hamcrest-core-1.3.jar')"
if errorlevel 1 (
    echo Failed to download Hamcrest!
    pause
    exit /b 1
)
echo Hamcrest downloaded successfully.
echo.

REM Verify downloads
if exist "%LIB_DIR%\junit-4.13.2.jar" (
    echo [OK] junit-4.13.2.jar
) else (
    echo [FAIL] junit-4.13.2.jar not found
    exit /b 1
)

if exist "%LIB_DIR%\hamcrest-core-1.3.jar" (
    echo [OK] hamcrest-core-1.3.jar
) else (
    echo [FAIL] hamcrest-core-1.3.jar not found
    exit /b 1
)

echo.
echo ========================================
echo All libraries downloaded successfully!
echo You can now run: run_tests.bat
echo ========================================
pause
