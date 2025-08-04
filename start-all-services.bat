@echo off
echo Starting Railway Reservation System Services...

echo.
echo Starting PaymentService on port 8084...
start "PaymentService" cmd /k "cd PaymentService && mvn spring-boot:run"

timeout /t 5

echo.
echo Starting BookingService on port 8085...
start "BookingService" cmd /k "cd BookingServices && mvn spring-boot:run"

timeout /t 5

echo.
echo Starting TrainService on port 8082...
start "TrainService" cmd /k "cd TrainService && mvn spring-boot:run"

timeout /t 5

echo.
echo Starting Angular Frontend on port 4200...
start "Frontend" cmd /k "cd railway-frontend && npm start"

echo.
echo All services are starting...
echo Check individual windows for startup status.
pause