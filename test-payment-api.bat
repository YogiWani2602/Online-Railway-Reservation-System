@echo off
echo Testing PaymentService API...

echo.
echo 1. Testing Health Endpoint:
curl -X GET http://localhost:8084/payments/health

echo.
echo.
echo 2. Testing Create Payment:
curl -X POST http://localhost:8084/payments/create ^
  -H "Content-Type: application/json" ^
  -d "{\"bookingId\":\"booking123\",\"userId\":\"user123\",\"amount\":1000.0,\"currency\":\"INR\"}"

echo.
echo.
echo 3. Testing Get Payment by Booking ID:
curl -X GET http://localhost:8084/payments/booking/booking123

pause