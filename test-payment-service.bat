@echo off
echo Testing PaymentService...

echo.
echo 1. Health Check:
curl -X GET http://localhost:8084/payments/health

echo.
echo.
echo 2. Create Payment:
curl -X POST http://localhost:8084/payments/create ^
  -H "Content-Type: application/json" ^
  -d "{\"bookingId\":\"booking123\",\"userId\":\"user123\",\"amount\":1000.0,\"currency\":\"INR\"}"

echo.
echo.
echo 3. Get Payment by Booking ID:
curl -X GET http://localhost:8084/payments/booking/booking123

echo.
echo.
echo PaymentService test completed.
pause