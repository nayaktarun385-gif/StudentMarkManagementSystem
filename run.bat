@echo off
title Apex University ERP - Spring Boot & MySQL
echo ==============================================================================
echo   APEX UNIVERSITY ERP - STARTING APPLICATION SERVER
echo   Primary Key Strategy: GenerationType.IDENTITY (MySQL AUTO_INCREMENT)
echo ==============================================================================
echo.

REM 1. Set JDK 21 Home
set "JAVA_HOME=C:\Users\ramesh\.p2\pool\plugins\org.eclipse.justj.openjdk.hotspot.jre.full.win32.x86_64_21.0.12.v20260826-1216\jre"
set "PATH=%JAVA_HOME%\bin;%~dp0.tools\apache-maven-3.9.6\bin;%PATH%"

echo [1/3] Verifying Java 21 environment...
java -version
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Java 21 runtime could not be located.
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo [2/3] Launching Apex University ERP on port 8080...
echo Server URL: http://localhost:8080
echo.

REM Automatically open browser after 5 seconds in background
start /b cmd /c "timeout /t 5 >nul & start http://localhost:8080"

REM 3. Run Spring Boot Application
call "%~dp0.tools\apache-maven-3.9.6\bin\mvn.cmd" spring-boot:run

pause
