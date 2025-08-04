# Railway Reservation System - Testing Guide

## 🚀 Quick Start

### 1. Start All Services
```bash
start-all-services.bat
```

### 2. Test Individual Services

#### PaymentService (Port 8084)
```bash
# Health Check
curl http://localhost:8084/payments/health

# Create Payment
curl -X POST http://localhost:8084/payments/create \
  -H "Content-Type: application/json" \
  -d '{"bookingId":"booking123","userId":"user123","amount":1000.0,"currency":"INR"}'
```

#### BookingService (Port 8085)
```bash
# Health Check
curl http://localhost:8085/health

# Create Booking
curl -X POST http://localhost:8085/bookings/book \
  -H "Content-Type: application/json" \
  -d '{"userId":"user123","trainId":"12345","journeyDate":"2025-01-01","passengers":[{"name":"John","age":30,"gender":"MALE"}]}'
```

## 📱 Frontend Testing Flow

1. **Search Trains** → http://localhost:4200/trains
2. **Select Train** → Click "Book Now"
3. **Add Passengers** → Fill passenger details
4. **Proceed to Payment** → Mock payment processing
5. **Success Page** → PNR generated and displayed

## 🔧 Troubleshooting

### Common Issues:
- **Port conflicts**: Check if ports 8082, 8084, 8085, 4200 are free
- **Service startup**: Wait 30 seconds between service starts
- **CORS errors**: Ensure all services have CORS enabled
- **Payment errors**: Check PaymentService logs for details

### Service Status:
- ✅ PaymentService: Mock payment processing
- ✅ BookingService: Mock booking creation
- ✅ Frontend: Complete booking flow
- ⚠️ TrainService: May need configuration
- ⚠️ Database: Services use in-memory storage

## 📋 Test Scenarios

### Happy Path:
1. Search trains by source/destination
2. Select available train
3. Add 1-3 passengers
4. Complete mock payment
5. Receive PNR confirmation

### Error Scenarios:
- Invalid passenger data
- Service unavailable
- Payment processing failure
- Network connectivity issues

## 🎯 Expected Results

- **Booking Creation**: Returns PNR and booking details
- **Payment Processing**: Mock success with payment ID
- **Success Page**: Displays PNR and confirmation
- **Error Handling**: User-friendly error messages