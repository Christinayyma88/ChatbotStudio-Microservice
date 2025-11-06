# ChatbotStudio Microservice

A Spring Boot microservice template with a well-structured architecture including controllers, services, configuration, aggregators, exception handling, and models.

## Project Structure

```
src/main/java/com/chatbot/microservice/
├── MicroserviceApplication.java    # Main Spring Boot application class
├── controller/                      # REST API controllers
│   └── UserController.java
├── service/                         # Business logic layer
│   └── UserService.java
├── config/                          # Configuration classes
│   ├── AppConfig.java
│   └── SwaggerConfig.java
├── aggregator/                      # Data aggregation components
│   ├── DataAggregator.java
│   └── ResponseAggregator.java
├── exception/                       # Exception handling
│   ├── CustomException.java
│   ├── ResourceNotFoundException.java
│   ├── ValidationException.java
│   └── GlobalExceptionHandler.java
└── model/                           # Data models
    ├── User.java
    └── ApiResponse.java
```

## Features

- **RESTful API**: Complete CRUD operations for User management
- **Exception Handling**: Global exception handler with custom exceptions
- **Data Aggregation**: Utility classes for aggregating and processing data
- **CORS Configuration**: Pre-configured CORS settings
- **Actuator**: Health checks and metrics endpoints
- **Multiple Profiles**: Development and production configurations

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Getting Started

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Run with Different Profiles

Development:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Production:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

## API Endpoints

### User Management

- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users/email/{email}` - Get user by email
- `POST /api/users` - Create a new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Health Check

- `GET /actuator/health` - Application health status
- `GET /actuator/info` - Application information
- `GET /actuator/metrics` - Application metrics

## Example API Usage

### Create User

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "email": "john@example.com"
  }'
```

### Get All Users

```bash
curl http://localhost:8080/api/users
```

### Get User by ID

```bash
curl http://localhost:8080/api/users/1
```

## Response Format

All API responses follow a standard format:

```json
{
  "success": true,
  "message": "Success message",
  "data": { }
}
```

## Exception Handling

The application includes a global exception handler that catches and formats exceptions:

- `CustomException` - Base custom exception class
- `ResourceNotFoundException` - For 404 errors
- `ValidationException` - For validation errors
- `GlobalExceptionHandler` - Centralized exception handling

## Configuration

### Application Properties

- `application.properties` - Base configuration
- `application-dev.properties` - Development environment
- `application-prod.properties` - Production environment

## Technologies Used

- Spring Boot 3.2.0
- Spring Web
- Spring Actuator
- Spring Validation
- Maven

## License

This project is a template for building microservices.
