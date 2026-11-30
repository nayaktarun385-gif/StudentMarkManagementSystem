@echo off
title Apex University ERP - MySQL Database Setup
echo ==============================================================================
echo   APEX UNIVERSITY ERP - MYSQL DATABASE PROVISIONING SCRIPT
echo ==============================================================================
echo.

set /p DB_USER=Enter MySQL Username (default: root): 
if "%DB_USER%"=="" set DB_USER=root

set /p DB_PASS=Enter MySQL Password (default: root): 
if "%DB_PASS%"=="" set DB_PASS=root

echo.
echo [1/2] Connecting to MySQL server and applying schema-mysql.sql...
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u %DB_USER% -p%DB_PASS% < "%~dp0src\main\resources\schema-mysql.sql"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo [SUCCESS] Database 'university_erp_db' and all 8 tables with AUTO_INCREMENT created successfully!
) else (
    echo.
    echo [WARNING] MySQL execution failed. Check credentials and ensure MySQL80 service is running.
)

echo.
pause
