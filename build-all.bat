@echo off
echo Building all PS038 services...
for %%S in (eureka-server auth-service book-service fine-service borrow-service api-gateway) do (
  echo Building %%S
  cd %%S
  call mvn clean package -DskipTests
  if errorlevel 1 (
    echo Build failed for %%S
    cd ..
    pause
    exit /b 1
  )
  cd ..
)
echo.
echo Build completed.
pause
