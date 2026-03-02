@echo off
REM Compile Script for FirstProj
REM Compiles all source files including tests

setlocal enabledelayedexpansion

set PROJECT_ROOT=%~dp0
set SRC_DIR=%PROJECT_ROOT%src
set BIN_DIR=%PROJECT_ROOT%bin
set LIB_DIR=%PROJECT_ROOT%lib
set CLASSPATH=%BIN_DIR%;%LIB_DIR%\junit-4.13.2.jar;%LIB_DIR%\hamcrest-core-1.3.jar

echo ========================================
echo Compiling FirstProj
echo ========================================
echo.

REM Check if lib directory exists
if not exist "%LIB_DIR%" (
    echo Creating lib directory...
    mkdir "%LIB_DIR%"
)

REM Check if bin directory exists
if not exist "%BIN_DIR%" (
    echo Creating bin directory...
    mkdir "%BIN_DIR%"
)

REM Compile all source files
echo Compiling all Java files...
javac -d "%BIN_DIR%" -cp "%CLASSPATH%" "%SRC_DIR%\com\sa\inte\*.java" "%SRC_DIR%\com\sa\mn\*.java" "%SRC_DIR%\com\sa\mna\*.java"

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo ========================================
pause
