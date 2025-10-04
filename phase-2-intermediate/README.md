# Phase 2 - Spring Boot Intermediate 🚀

This phase demonstrates intermediate Spring Boot concepts with focus on security, error handling, testing, and monitoring.

## 🎯 Learning Objectives

By the end of this phase, you will understand:
- Global exception handling with `@ControllerAdvice` and `@ExceptionHandler`
- JWT-based authentication and authorization with Spring Security
- Custom validation and error responses
- HATEOAS implementation for RESTful APIs
- API versioning strategies
- Comprehensive testing with JUnit, Mockito, and MockMvc
- Application monitoring with Spring Boot Actuator
- Custom health indicators and metrics

## 🛠️ Implemented Features

### Error Handling & Exception Management
✅ **Global Exception Handler** (`GlobalExceptionHandler.java`)
- Custom error response structure
- Handles validation errors, authentication failures, and resource not found
- Structured error responses with timestamps and request details

✅ **Custom Exceptions** (`CustomExceptions.java`)
- `ResourceNotFoundException` for missing resources
- `ResourceConflictException` for business conflicts
- `BusinessValidationException` for validation errors
- `UnauthorizedException` for access control

### Security & Authentication
✅ **JWT Implementation**
- JWT token generation and validation
- Stateless authentication
- Role-based authorization

✅ **User Management** (`User.java`, `UserRepository.java`)
- User entity implementing `UserDetails`
- Password encoding with BCrypt
- Role-based access control (USER, ADMIN, MANAGER)

✅ **Authentication Controller** (`AuthController.java`)
- `/api/v1/auth/login` - User authentication
- `/api/v1/auth/register` - User registration
- `/api/v1/auth/me` - Current user information

### API Design & Data Management
✅ **Product Management** (`Product.java`, `ProductRepository.java`)
- Complete CRUD operations
- Custom query methods
- Pagination support
- Price range filtering

✅ **Validation & DTOs** (`AuthDto.java`)
- Input validation with Bean Validation
- Structured request/response objects
- Custom validation messages

### Testing & Quality
✅ **Comprehensive Testing Setup**
- JUnit 5 and Mockito integration
- Spring Security Test support
- Testcontainers for integration testing
- JaCoCo for code coverage reporting

### Monitoring & Observability
✅ **Spring Boot Actuator**
- Health checks, metrics, and application info
- Custom health indicators
- Environment and configuration endpoints

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- IDE of choice

### Running the Application

1. **Navigate to Phase 2 directory**:
   ```bash
   cd phase-2-intermediate
   ```

2. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

3. **Access the application**:
   - Main application: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console
   - Actuator endpoints: http://localhost:8080/actuator

### Testing the Features

#### Authentication Flow:
```bash
# Register a new user
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"john","email":"john@example.com","password":"password123","firstName":"John","lastName":"Doe"}'

# Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"password123"}'

# Get current user info (requires authentication)
curl -X GET http://localhost:8080/api/v1/auth/me \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### Error Handling:
```bash
# Test validation error
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"","email":"invalid-email"}'

# Test resource not found
curl -X GET http://localhost:8080/api/users/999
```

#### Health Monitoring:
```bash
# Check application health
curl http://localhost:8080/actuator/health

# Check application info
curl http://localhost:8080/actuator/info

# Check metrics
curl http://localhost:8080/actuator/metrics
```

### Running Tests

```bash
# Run all tests
mvn test

# Run tests with coverage report
mvn test jacoco:report

# View coverage report
open target/site/jacoco/index.html
```

## 📚 Key Learning Points

1. **Global Exception Handling**: Centralized error management with consistent response structure
2. **JWT Security**: Stateless authentication with role-based authorization
3. **Input Validation**: Bean validation with custom error messages
4. **API Versioning**: RESTful API design with proper versioning
5. **Testing Strategy**: Comprehensive testing approach with security testing
6. **Monitoring**: Application observability with Actuator endpoints

## 📁 Project Structure

```
phase-2-intermediate/
├── src/main/java/com/springboot/intermediate/
│   ├── Phase2IntermediateApplication.java
│   ├── controller/
│   │   └── AuthController.java
│   ├── entity/
│   │   ├── User.java
│   │   └── Product.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   └── ProductRepository.java
│   ├── dto/
│   │   └── AuthDto.java
│   ├── exception/
│   │   ├── CustomExceptions.java
│   │   └── GlobalExceptionHandler.java
│   └── security/ (planned)
│   └── config/ (planned)
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

---

---

**Navigation:**
[🏠 Main Repository](../README.md) | **Previous:** [← Phase 1: Basics](../phase-1-basics/README.md) | **Next:** [Phase 3: Advanced →](../phase-3-advanced/README.md)
