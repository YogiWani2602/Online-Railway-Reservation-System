# Railway Reservation System

A comprehensive microservices-based Railway Reservation System built with Spring Boot, Spring Cloud, and Angular with reactive programming support.

## 🚀 Features

### Core Features
- **User Authentication & Authorization**: JWT-based authentication with role-based access control
- **Train Management**: Search, view, and manage train schedules and availability
- **Booking System**: Real-time seat booking with PNR generation
- **Payment Integration**: Secure payment processing with Stripe
- **Admin Dashboard**: Comprehensive management interface for trains and bookings
- **Reactive Programming**: Non-blocking, asynchronous operations using Project Reactor

### Technical Features
- **Microservices Architecture**: Loosely coupled, independently deployable services
- **Service Discovery**: Eureka Server for automatic service registration and discovery
- **API Gateway**: Centralized routing and load balancing
- **Database Support**: PostgreSQL with reactive R2DBC support
- **Containerization**: Docker support for all services
- **Real-time Updates**: WebFlux for reactive web applications

## 🏗️ Architecture

The system consists of the following microservices:

1. **Eureka Server** (Port: 8761): Service discovery and registration
2. **API Gateway** (Port: 8088): Request routing and load balancing
3. **User Service** (Port: 8083): Authentication, authorization, and user management
4. **Train Service** (Port: 8082): Train information and availability management
5. **Booking Service** (Port: 8081): Ticket booking and reservation management
6. **Payment Service** (Port: 8084): Payment processing with Stripe integration
7. **Angular Frontend** (Port: 4200): Reactive user interface

## 🛠️ Tech Stack

### Backend
- **Framework**: Spring Boot 3.2.3
- **Reactive**: Spring WebFlux, Project Reactor
- **Security**: Spring Security with JWT
- **Data**: Spring Data JPA, Spring Data R2DBC
- **Cloud**: Spring Cloud Gateway, Eureka, OpenFeign
- **Database**: PostgreSQL
- **Payment**: Stripe API
- **Build**: Maven

### Frontend
- **Framework**: Angular 16
- **Reactive**: RxJS
- **UI**: Angular Material
- **Payment**: Stripe.js
- **Build**: Angular CLI

### DevOps
- **Containerization**: Docker
- **Orchestration**: Docker Compose
- **Database**: PostgreSQL, MongoDB (optional for logs)

## 🚦 Getting Started

### Prerequisites
- Java 17 or higher
- Node.js 18+ and npm
- Docker and Docker Compose
- PostgreSQL (if running locally)

### Quick Start with Docker

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd "Online Railway Reservation system"
   ```

2. **Build all services**
   ```bash
   # Windows
   build-all.bat
   
   # Linux/Mac
   chmod +x build-all.sh
   ./build-all.sh
   ```

3. **Start the system**
   ```bash
   docker-compose up -d
   ```

4. **Access the application**
   - Frontend: http://localhost:4200
   - API Gateway: http://localhost:8088
   - Eureka Dashboard: http://localhost:8761

### Manual Setup

1. **Start PostgreSQL**
   ```bash
   # Create databases
   createdb railway_user_db
   createdb railway_train_db
   createdb railway_booking_db
   createdb railway_payment_db
   ```

2. **Start services in order**
   ```bash
   # 1. Eureka Server
   cd Eureka_Server && mvn spring-boot:run
   
   # 2. API Gateway
   cd APIGateway_Service && mvn spring-boot:run
   
   # 3. User Service
   cd UserService && mvn spring-boot:run
   
   # 4. Train Service
   cd TrainService && mvn spring-boot:run
   
   # 5. Booking Service
   cd BookingServices && mvn spring-boot:run
   
   # 6. Payment Service
   cd PaymentService && mvn spring-boot:run
   
   # 7. Frontend
   cd railway-frontend && npm start
   ```

## 📚 API Documentation

### Authentication Endpoints
```
POST /api/auth/signup    - Register new user
POST /api/auth/signin    - User login
GET  /api/test/user      - User protected route
GET  /api/test/admin     - Admin protected route
```

### Train Management
```
GET    /trains              - Get all trains
GET    /trains/{id}         - Get train by ID
POST   /trains              - Create train (Admin)
PUT    /trains/{id}         - Update train (Admin)
DELETE /trains/{id}         - Delete train (Admin)
GET    /trains/search       - Search trains
```

### Booking Management
```
POST   /bookings/book       - Create booking
GET    /bookings/getall     - Get all bookings
GET    /bookings/pnr/{pnr}  - Get booking by PNR
PUT    /bookings/cancel/{id} - Cancel booking
```

### Payment Processing
```
POST   /payments/create     - Create payment intent
POST   /payments/confirm/{id} - Confirm payment
GET    /payments/booking/{id} - Get payment by booking
GET    /payments/user/{id}  - Get user payments
POST   /payments/refund/{id} - Refund payment
```

## 🔐 Security

### Authentication Flow
1. User registers/logs in through User Service
2. JWT token is generated and returned
3. Token is included in subsequent requests
4. API Gateway validates tokens before routing

### Role-Based Access Control
- **USER**: Can search trains, make bookings, view booking history
- **ADMIN**: Can manage trains, view all bookings, access admin dashboard

## 🔧 Configuration

### Environment Variables
```bash
# Database
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/railway_db
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres

# Stripe
STRIPE_API_KEY=sk_test_your_stripe_secret_key
STRIPE_PUBLISHABLE_KEY=pk_test_your_stripe_publishable_key

# JWT
JWT_SECRET=your_jwt_secret_key
JWT_EXPIRATION=86400000
```

### Stripe Setup
1. Create a Stripe account at https://stripe.com
2. Get your API keys from the Stripe dashboard
3. Update the configuration in PaymentService
4. Configure webhook endpoints for payment confirmations

## 🐳 Docker Deployment

The system includes comprehensive Docker support:

- **Individual Dockerfiles** for each service
- **Docker Compose** for orchestration
- **Multi-stage builds** for optimized images
- **Health checks** for service monitoring

```bash
# Build and start all services
docker-compose up --build

# Scale specific services
docker-compose up --scale booking-service=3

# View logs
docker-compose logs -f [service-name]
```

## 🧪 Testing

### Unit Tests
```bash
# Run tests for all services
mvn test

# Run tests for specific service
cd UserService && mvn test
```

### Integration Tests
```bash
# Start test environment
docker-compose -f docker-compose.test.yml up

# Run integration tests
mvn verify
```

## 📊 Monitoring

- **Eureka Dashboard**: http://localhost:8761
- **Application Health**: http://localhost:8088/actuator/health
- **Service Metrics**: Available through Spring Boot Actuator

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Troubleshooting

### Common Issues

1. **Services not registering with Eureka**
   - Check Eureka server is running
   - Verify network connectivity
   - Check application.properties configuration

2. **Database connection issues**
   - Ensure PostgreSQL is running
   - Verify database credentials
   - Check database exists

3. **Payment processing failures**
   - Verify Stripe API keys
   - Check webhook configuration
   - Review Stripe dashboard for errors

4. **Frontend not loading**
   - Check API Gateway is running
   - Verify CORS configuration
   - Check browser console for errors

### Support

For support and questions, please open an issue in the repository.