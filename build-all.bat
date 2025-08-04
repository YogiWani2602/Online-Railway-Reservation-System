@echo off
echo Building Railway Reservation System...

echo.
echo Building Eureka Server...
cd Eureka_Server
call mvn clean package -DskipTests
cd ..

echo.
echo Building API Gateway...
cd APIGateway_Service
call mvn clean package -DskipTests
cd ..

echo.
echo Building User Service...
cd UserService
call mvn clean package -DskipTests
cd ..

echo.
echo Building Train Service...
cd TrainService
call mvn clean package -DskipTests
cd ..

echo.
echo Building Booking Service...
cd BookingServices
call mvn clean package -DskipTests
cd ..

echo.
echo Building Payment Service...
cd PaymentService
call mvn clean package -DskipTests
cd ..

echo.
echo Building Angular Frontend...
cd railway-frontend
call npm install
call npm run build --prod
cd ..

echo.
echo All services built successfully!
echo Run 'docker-compose up' to start the system.