

# User Service

User Service is a production-style Spring Boot microservice responsible for:

- User registration
- User authentication
- JWT token generation
- Role-based user management
- Secure authentication APIs
- Spring Security integration

This service is part of the AI Hiring Platform microservices architecture.

---

# Tech Stack

- Java 17
- Spring Boot 3
- Spring Security
- Spring Data JPA
- PostgreSQL
- JWT Authentication
- Swagger/OpenAPI
- Maven
- Lombok
- Actuator

---

# Project Structure

```text
user-service/
│
├── src/main/java/com/aihiringplatform/user/
│   │
│   ├── config/
│   │   ├── CorsConfig
│   │   ├── KafkaConsumerConfig
│   │   ├── KafkaProducerConfig
│   │   ├── SecurityConfig
│   │   └── SwaggerConfig
│   │
│   ├── controller/
│   │   └── AuthController
│   │
│   ├── dto/
│   │   ├── AuthResponse
│   │   ├── LoginRequest
│   │   └── RegisterRequest
│   │
│   ├── entity/
│   │   ├── Role
│   │   └── User
│   │
│   ├── exception/
│   │   └── GlobalExceptionHandler
│   │
│   ├── repository/
│   │   └── UserRepository
│   │
│   ├── security/
│   │   ├── CustomUserDetailsService
│   │   ├── JwtFilter
│   │   └── JwtUtil
│   │
│   ├── service/
│   │   ├── AuthService
│   │   └── AuthServiceImpl
│   │
│   ├── util/
│   │
│   └── UserServiceApplication
│
├── src/main/resources/
│   └── application.yaml
│
└── pom.xml
```

---

# Features

## Authentication System

Supports:
- User Registration
- User Login
- JWT Token Generation
- Password Encryption
- Stateless Authentication

---

## Role-Based Access

Supported Roles:
- ADMIN
- RECRUITER
- CANDIDATE

---

## JWT Security

Implements:
- JWT token generation
- JWT validation
- Spring Security filter chain
- Stateless session management

---

## Swagger Documentation

Interactive API testing using Swagger UI.

---

## PostgreSQL Integration

Stores:
- User profile information
- Encrypted passwords
- User roles
- Account creation timestamps

---

# Authentication Flow

```text
Register/Login Request
        ↓
AuthController
        ↓
AuthService
        ↓
Spring Security AuthenticationManager
        ↓
JWT Token Generated
        ↓
Token Returned to Client
```

---

# API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Authenticate user |

---

# Register API

## Endpoint

```text
POST /api/auth/register
```

## Request Body

```json
{
  "name": "Suraj",
  "email": "suraj@gmail.com",
  "password": "password123",
  "role": "CANDIDATE"
}
```

## Response

```json
{
  "token": "jwt-token"
}
```

---

# Login API

## Endpoint

```text
POST /api/auth/login
```

## Request Body

```json
{
  "email": "suraj@gmail.com",
  "password": "password123"
}
```

## Response

```json
{
  "token": "jwt-token"
}
```

---

# Swagger Documentation

Access Swagger UI:

```text
http://localhost:8081/swagger-ui/index.html
```

---

# PostgreSQL Setup

## Create Database

```bash
createdb userdb
```

## Verify Database

```bash
psql -l
```

---

# Application Configuration

Configured in:

```text
src/main/resources/application.yaml
```

Includes:
- PostgreSQL
- JWT
- Spring Security
- Swagger/OpenAPI
- Kafka
- CORS

---

# Run Application

## Build Project

```bash
mvn clean install
```

## Run Application

```bash
mvn spring-boot:run
```

---

# Current Engineering Concepts Implemented

- Microservices Architecture
- Layered Architecture
- DTO Pattern
- Repository Pattern
- Spring Security
- JWT Authentication
- Exception Handling
- Swagger/OpenAPI
- PostgreSQL Integration
- REST APIs
- Validation
- Stateless Authentication

---

# Security Features

- BCrypt password encryption
- Stateless JWT authentication
- AuthenticationManager integration
- Spring Security filter chain
- Protected API architecture

---

# Future Enhancements

- Refresh Tokens
- OAuth2 Login
- Google Authentication
- Role-based authorization
- Redis session/token blacklist
- API rate limiting
- Audit logging
- Email verification
- Password reset
- Kafka event publishing
- Observability
- Prometheus + Grafana
- Distributed tracing

---

# Service Status

Current Status:

- Application running successfully on port `8081`
- PostgreSQL integration working
- Swagger working
- JWT authentication working
- Register API working
- Login API working
- Spring Security configured
- Kafka configs ready

---

# Actuator

Health endpoint:

```text
http://localhost:8081/actuator/health
```

---

# Author

AI Hiring Platform Backend Engineering