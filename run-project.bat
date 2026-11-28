@echo off
title PS038 E-Library - Microservices Launcher
echo Starting PS038 Enterprise E-Library...
echo.
start "EUREKA SERVER" cmd /k "cd /d %~dp0eureka-server && mvn spring-boot:run"
timeout /t 8 /nobreak >nul
start "AUTH SERVICE" cmd /k "cd /d %~dp0auth-service && mvn spring-boot:run"
start "BOOK SERVICE" cmd /k "cd /d %~dp0book-service && mvn spring-boot:run"
start "FINE SERVICE" cmd /k "cd /d %~dp0fine-service && mvn spring-boot:run"
start "BORROW SERVICE" cmd /k "cd /d %~dp0borrow-service && mvn spring-boot:run"
start "API GATEWAY" cmd /k "cd /d %~dp0api-gateway && mvn spring-boot:run"
echo.
echo Services are launching in separate windows.
echo Eureka: http://localhost:8761
echo Gateway: http://localhost:8080
pause
