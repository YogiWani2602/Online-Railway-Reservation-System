# Railway Reservation System

A microservices-based Railway Reservation System built with Spring Boot and Angular.

## Features

- User and Admin authentication with JWT
- Train search and booking
- Payment processing with Stripe
- Booking history
- Admin dashboard for train and booking management

## Architecture

The system consists of the following microservices:

1. **User Service**: Handles user authentication and authorization
2. **Train Service**: Manages train details and availability
3. **Booking Service**: Handles ticket booking and cancellation
4. **Payment Service**: Processes payments using Stripe
5. **API Gateway**: Routes requests to appropriate services
6. **Eureka Server**: Service discovery

## Tech Stack

### Backend
- Spring Boot
- Spring Cloud (Gateway, Eureka, Feign)
- Spring Security with JWT
- Spring Data JPA
- MySQL/PostgreSQL
- Stripe API

### Frontend
- Angular
- RxJS
- Angular Material
- Stripe.js

### DevOps
- Docker
- Docker Compose

## Getting Started

### Prerequisites
- Java 17
- Node.js and npm
- Docker and Docker Compose

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application using Docker Compose:

```bash
docker-compose up
```

4. Access the application at http://localhost:4200

## API Endpoints

### User Service
- POST /api/auth/signup - Register a new user
- POST /api/auth/signin - Login and get JWT token

### Train Service
- GET /trains - Get all trains
- GET /trains/{id} - Get train by ID
- POST /trains - Add a new train (Admin only)
- PUT /trains/{id} - Update train details (Admin only)
- DELETE /trains/{id} - Delete a train (Admin only)
- GET /trains/search?source={source}&destination={destination} - Search trains by source and destination

### Booking Service
- POST /bookings/book - Book a ticket
- GET /bookings/getall - Get all bookings
- GET /bookings/pnr/{pnr} - Get booking by PNR
- PUT /bookings/cancel/{id} - Cancel a booking
- POST /bookings/payment - Process payment for a booking

### Payment Service
- POST /payments/process - Process a payment
- GET /payments/user/{userId} - Get payments by user ID
- GET /payments/booking/{bookingId} - Get payment by booking ID

## Security

The application implements role-based access control:
- Users can search trains and make bookings
- Admins can manage trains and view all bookings

JWT tokens are used for authentication and authorization across all services.

## Deployment

The application is containerized using Docker and can be deployed using Docker Compose or to a Kubernetes cluster.