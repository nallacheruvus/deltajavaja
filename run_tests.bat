@echo off
REM Test Runner Script for FirstProj
REM This script compiles and runs all JUnit tests

setlocal enabledelayedexpansion

set PROJECT_ROOT=%~dp0
set SRC_DIR=%PROJECT_ROOT%src
set BIN_DIR=%PROJECT_ROOT%bin
set LIB_DIR=%PROJECT_ROOT%lib
set CLASSPATH=%BIN_DIR%;%LIB_DIR%\junit-4.13.2.jar;%LIB_DIR%\hamcrest-core-1.3.jar

echo ========================================
echo JUnit Test Runner for FirstProj
echo ========================================
echo.

REM Check if lib directory exists, if not create it
if not exist "%LIB_DIR%" (
    echo Creating lib directory...
    mkdir "%LIB_DIR%"
)

REM Compile all source files
echo [1/3] Compiling source files...
javac -d "%BIN_DIR%" -cp "%CLASSPATH%" "%SRC_DIR%\com\sa\inte\*.java" "%SRC_DIR%\com\sa\mn\*.java"
if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Compilation successful!
echo.

REM Run all tests
echo [2/3] Running JUnit tests...
java -cp "%CLASSPATH%" org.junit.runner.JUnitCore ^
    com.sa.inte.IFaceATest ^
    com.sa.inte.IFaceBTest ^
    com.sa.inte.IFaceCTest ^
    com.sa.inte.NoteBooksTest ^
    com.sa.mn.MnClsTest ^
    com.sa.mn.IFaceAImplTest ^
    com.sa.mn.MnClsATest ^
    com.sa.mn.MnClsBTest

echo.
echo [3/3] Test run completed!
echo ========================================
pause
