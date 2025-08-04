# Railway Reservation System - Build and Run Guide

## Prerequisites
- Java 17
- Maven 3.6+
- Node.js 16+ and npm
- Docker and Docker Compose
- PostgreSQL (if running without Docker)

## Build and Run Instructions

### Option 1: Using Docker Compose (Recommended)

1. **Clone and navigate to project directory**
```bash
cd "Online Railway Reservation system"
```

2. **Build and run all services**
```bash
docker-compose up --build
```

3. **Access the application**
- Frontend: http://localhost:4200
- API Gateway: http://localhost:8080
- Eureka Server: http://localhost:8761

### Option 2: Manual Build and Run

#### Backend Services

1. **Start Eureka Server**
```bash
cd EurekaServer
mvn clean install
mvn spring-boot:run
```

2. **Start API Gateway**
```bash
cd ApiGateway
mvn clean install
mvn spring-boot:run
```

3. **Start User Service**
```bash
cd UserService
mvn clean install
mvn spring-boot:run
```

4. **Start Train Service**
```bash
cd TrainService
mvn clean install
mvn spring-boot:run
```

5. **Start Booking Service**
```bash
cd BookingService
mvn clean install
mvn spring-boot:run
```

6. **Start Payment Service**
```bash
cd PaymentService
mvn clean install
mvn spring-boot:run
```

#### Frontend

```bash
cd frontend
npm install
npm start
```

## Service Ports

- Eureka Server: 8761
- API Gateway: 8080
- User Service: 8081
- Train Service: 8082
- Booking Service: 8083
- Payment Service: 8084
- Frontend: 4200

## Database Configuration

Each service requires PostgreSQL database. Update `application.yml` in each service:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/railway_db
    username: your_username
    password: your_password
```

## Environment Variables

Set these environment variables for Payment Service:
```bash
STRIPE_SECRET_KEY=your_stripe_secret_key
```

## Troubleshooting

1. **Port conflicts**: Ensure all ports are available
2. **Database connection**: Verify PostgreSQL is running and accessible
3. **Service discovery**: Wait for Eureka Server to start before other services
4. **Build failures**: Run `mvn clean install` in each service directory