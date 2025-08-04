@echo off
echo Starting PaymentService with JMX disabled...
cd /d "C:\Users\YOGWANI\Desktop\Online Railway Reservation system\PaymentService"
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dcom.sun.management.jmxremote=false -Djava.awt.headless=true"
pause