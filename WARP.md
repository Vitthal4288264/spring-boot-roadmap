# WARP.md

This file provides guidance to WARP (warp.dev) when working with code in this repository.

## Repository Overview

This is a **Spring Boot Learning Roadmap** repository - an educational project structured in four progressive phases to teach Spring Boot development from basics to advanced microservices architecture. All phases are now implemented with working code examples.

## Common Development Commands

### Phase 1 - Basics (Maven-based)
Navigate to the phase directory:

```bash
cd phase-1-basics
```

**Build and Run:**
```bash
# Clean and compile
mvn clean compile

# Run the application
mvn spring-boot:run

# Package as JAR
mvn clean package

# Run packaged JAR
java -jar target/phase-1-basics-1.0.0.jar
```

### Phase 2 - Intermediate (Maven-based)
Navigate to the phase directory:

```bash
cd phase-2-intermediate
```

**Build and Run:**
```bash
# Run the application
mvn spring-boot:run

# Run with specific profile
mvn spring-boot:run -Dspring-boot.run.profiles=prod

# Run tests with coverage
mvn test jacoco:report
```

**Testing Security Features:**
```bash
# Run all tests including security tests
mvn test

# Run integration tests
mvn test -Dtest="*IntegrationTest"
```

### Phase 3 - Advanced (Multi-module Maven)
This is a multi-module project. Navigate to the phase directory:

```bash
cd phase-3-advanced
```

**Build All Modules:**
```bash
# Build all modules
mvn clean install

# Build specific module
cd eureka-server && mvn spring-boot:run
cd ../config-server && mvn spring-boot:run
cd ../api-gateway && mvn spring-boot:run
cd ../user-service && mvn spring-boot:run
```

**Service Startup Order:**
```bash
# 1. Start Eureka Server (Service Discovery)
cd eureka-server && mvn spring-boot:run &

# 2. Start Config Server (Configuration Management)
cd ../config-server && mvn spring-boot:run &

# 3. Start API Gateway
cd ../api-gateway && mvn spring-boot:run &

# 4. Start User Service
cd ../user-service && mvn spring-boot:run &
```

### Phase 4 - Microservices (Multi-module Maven)
This is a distributed microservices architecture:

```bash
cd phase-4-microservices
```

**Build All Microservices:**
```bash
# Build all services
mvn clean install

# Start services in proper order
cd user-service && mvn spring-boot:run -Dserver.port=8081 &
cd ../product-service && mvn spring-boot:run -Dserver.port=8082 &
cd ../order-service && mvn spring-boot:run -Dserver.port=8083 &
cd ../notification-service && mvn spring-boot:run -Dserver.port=8084 &
```

**Testing Resilience Features:**
```bash
# Test circuit breaker
curl http://localhost:8083/api/orders/1

# Monitor health endpoints
curl http://localhost:8081/actuator/health
curl http://localhost:8082/actuator/health
curl http://localhost:8083/actuator/health
```

**Common Testing Commands (All Phases):**
```bash
# Run all tests
mvn test

# Run with coverage
mvn test jacoco:report

# Run specific test class
mvn test -Dtest=ClassNameTest

# Run integration tests
mvn test -Dtest="*IntegrationTest"

# Run tests in specific package
mvn test -Dtest="com.springboot.*.controller.*Test"
```

**Useful Development Commands:**
```bash
# Check dependency tree
mvn dependency:tree

# Check for updates
mvn versions:display-dependency-updates

# Generate sources (if needed)
mvn generate-sources

# Clean all modules (for multi-module projects)
mvn clean -pl .
```

## Architecture and Structure

### High-Level Repository Structure
This is a **phase-based learning repository** with comprehensive implementations:

```
spring-boot-roadmap/
├── phase-1-basics/              # Basic Spring Boot application
│   ├── src/main/java/           # Standard Spring Boot structure
│   ├── src/main/resources/      # Configuration files
│   └── pom.xml                  # Maven configuration
├── phase-2-intermediate/        # Security, error handling, testing
│   ├── src/main/java/com/springboot/intermediate/
│   │   ├── controller/          # REST controllers with versioning
│   │   ├── service/             # Business logic layer
│   │   ├── repository/          # JPA repositories
│   │   ├── entity/              # JPA entities with validation
│   │   ├── dto/                 # Data transfer objects
│   │   ├── security/            # JWT security configuration
│   │   ├── exception/           # Global exception handling
│   │   └── config/              # Configuration classes
│   └── pom.xml                  # Maven with security dependencies
├── phase-3-advanced/            # Spring Cloud microservices ecosystem
│   ├── eureka-server/           # Service discovery server
│   ├── config-server/           # Centralized configuration
│   ├── api-gateway/             # API gateway and routing
│   ├── user-service/            # Sample microservice
│   └── pom.xml                  # Multi-module parent POM
├── phase-4-microservices/       # Distributed microservices
│   ├── user-service/            # User management service
│   ├── product-service/         # Product catalog service
│   ├── order-service/           # Order processing with circuit breakers
│   ├── notification-service/    # Event-driven notifications
│   └── pom.xml                  # Parent POM with Resilience4j
└── resources/                   # Additional learning materials
```

### Phase-by-Phase Architecture

#### Phase 1: Basics Architecture
**Package Structure:**
- `com.springboot.basics` - Base package
  - Standard Spring Boot layered architecture
  - Basic REST controllers and JPA integration

**Key Technologies:**
- Spring Boot 3.2.0 with Java 17
- Spring Web, Spring Data JPA
- H2, MySQL, PostgreSQL support
- Profile-based configuration

#### Phase 2: Intermediate Architecture  
**Package Structure:**
- `com.springboot.intermediate` - Base package
  - `controller/` - Versioned REST controllers (`/api/v1`)
  - `service/` - Business logic with validation
  - `repository/` - JPA repositories with custom queries
  - `entity/` - JPA entities implementing UserDetails
  - `dto/` - Request/response DTOs with validation
  - `security/` - JWT authentication and authorization
  - `exception/` - Global exception handling with @ControllerAdvice

**Key Technologies:**
- Spring Security with JWT
- Bean validation and custom error responses
- HATEOAS for RESTful API design
- Spring Boot Actuator for monitoring
- Comprehensive testing with MockMvc
- JaCoCo for code coverage

#### Phase 3: Advanced Spring Cloud Architecture
**Multi-module Structure:**
- `eureka-server/` - Netflix Eureka service registry
- `config-server/` - Spring Cloud Config server
- `api-gateway/` - Spring Cloud Gateway
- `user-service/` - Sample microservice with Eureka client

**Key Technologies:**
- Spring Cloud 2023.0.0
- Netflix Eureka for service discovery
- Spring Cloud Config for centralized configuration
- Spring Cloud Gateway for API routing
- Advanced profile management

#### Phase 4: Microservices Architecture
**Distributed Services:**
- `user-service` (Port 8081) - User management
- `product-service` (Port 8082) - Product catalog
- `order-service` (Port 8083) - Order processing with circuit breakers
- `notification-service` (Port 8084) - Event-driven notifications

**Key Technologies:**
- Spring Cloud with Eureka discovery
- OpenFeign for inter-service communication
- Resilience4j for circuit breakers and retry patterns
- Spring Boot Actuator for health monitoring
- Distributed tracing capabilities

### Learning Progression
1. **Phase 1 (IMPLEMENTED)**: Spring Boot basics, REST APIs, database integration, profiles
2. **Phase 2 (IMPLEMENTED)**: Security, JWT, error handling, validation, testing, monitoring
3. **Phase 3 (IMPLEMENTED)**: Spring Cloud, service discovery, API gateway, config management
4. **Phase 4 (IMPLEMENTED)**: Microservices, resilience patterns, inter-service communication

## Development Context

### Working with This Repository
- **All phases are fully implemented** with working code examples and comprehensive features
- **Primary purpose is education** - focus on learning concepts with practical implementations
- **Maven-based builds** - all phases use Maven with appropriate dependency management
- **Profile-driven configuration** - all phases support environment-specific configurations
- **Progressive complexity** - each phase builds upon the previous with more advanced features

### When Adding New Code
- **Phase 1**: Follow `com.springboot.basics` package structure
- **Phase 2**: Follow `com.springboot.intermediate` structure with security considerations
- **Phase 3**: Add new services as separate modules under the parent POM
- **Phase 4**: Add new microservices with proper service discovery and resilience patterns
- Use Spring Boot conventions and annotations appropriate to each phase
- Configure features in the appropriate `application*.properties` files
- Consider microservices communication patterns for phases 3 and 4

### Application Access Points

#### Phase 1 - Basics:
- **Main application**: http://localhost:8080
- **H2 Console**: http://localhost:8080/h2-console
- **Actuator**: http://localhost:8080/actuator

#### Phase 2 - Intermediate:
- **Main application**: http://localhost:8080
- **Authentication**: POST http://localhost:8080/api/v1/auth/login
- **Registration**: POST http://localhost:8080/api/v1/auth/register
- **H2 Console**: http://localhost:8080/h2-console
- **Actuator**: http://localhost:8080/actuator

#### Phase 3 - Advanced (Multi-service):
- **Eureka Server**: http://localhost:8761
- **Config Server**: http://localhost:8888
- **API Gateway**: http://localhost:8080
- **User Service**: http://localhost:8081 (or via Gateway)

#### Phase 4 - Microservices:
- **User Service**: http://localhost:8081
- **Product Service**: http://localhost:8082
- **Order Service**: http://localhost:8083
- **Notification Service**: http://localhost:8084
- **Health Checks**: `/actuator/health` on each service

### Educational Focus Areas
- **Phase 1**: Core Spring Boot concepts, REST API development, database integration, profiles
- **Phase 2**: Security with JWT, error handling, validation, testing, monitoring, HATEOAS
- **Phase 3**: Spring Cloud ecosystem, service discovery, API gateway, centralized configuration
- **Phase 4**: Microservices patterns, resilience, circuit breakers, inter-service communication
- **Progressive learning**: Each phase demonstrates increasingly sophisticated architectural patterns
- **Hands-on practice**: Complete working examples with comprehensive feature demonstrations

### Testing Strategy by Phase
- **Phase 1**: Basic unit tests and integration tests
- **Phase 2**: Security testing, MockMvc, validation testing, exception handling tests
- **Phase 3**: Service integration testing, configuration testing
- **Phase 4**: Distributed testing, circuit breaker testing, resilience testing
