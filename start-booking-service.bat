@echo off
echo Starting BookingService on port 8085...
cd "BookingServices"
mvn clean install -DskipTests
mvn spring-boot:run
pause