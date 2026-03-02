@echo off
REM Compile and Run Individual Test Script
REM Usage: test_single.bat <test_class_name>
REM Example: test_single.bat IFaceATest

setlocal enabledelayedexpansion

set PROJECT_ROOT=%~dp0
set SRC_DIR=%PROJECT_ROOT%src
set BIN_DIR=%PROJECT_ROOT%bin
set LIB_DIR=%PROJECT_ROOT%lib
set CLASSPATH=%BIN_DIR%;%LIB_DIR%\junit-4.13.2.jar;%LIB_DIR%\hamcrest-core-1.3.jar

if "%~1"=="" (
    echo Usage: test_single.bat ^<test_class_name^>
    echo Example: test_single.bat IFaceATest
    echo.
    echo Available tests:
    echo   - IFaceATest
    echo   - IFaceBTest
    echo   - IFaceCTest
    echo   - NoteBooksTest
    echo   - MnClsTest
    echo   - IFaceAImplTest
    echo   - MnClsATest
    echo   - MnClsBTest
    pause
    exit /b 1
)

echo ========================================
echo Running Test: %~1
echo ========================================
echo.

REM Compile all source files
echo Compiling source files...
javac -d "%BIN_DIR%" -cp "%CLASSPATH%" "%SRC_DIR%\com\sa\inte\*.java" "%SRC_DIR%\com\sa\mn\*.java"
if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo.

REM Run specific test
java -cp "%CLASSPATH%" org.junit.runner.JUnitCore com.sa.%~1

echo.
echo Test run completed!
echo ========================================
pause
