# Phase 1: Spring Boot Basics 🌱

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2+-green.svg)](https://spring.io/projects/spring-boot)
[![H2](https://img.shields.io/badge/Database-H2-blue.svg)](https://www.h2database.com/)

> Master the fundamentals of Spring Boot with hands-on examples covering auto-configuration, REST APIs, data persistence, and essential development patterns.

## 🎯 Learning Objectives

By completing this phase, you will understand:
- **Spring Boot fundamentals** and auto-configuration magic
- **REST API development** with Spring Web MVC
- **Data persistence** with Spring Data JPA
- **Multiple database configurations** (H2, MySQL, PostgreSQL)
- **Application profiles** for different environments
- **Background processing** with Spring Batch
- **Development productivity** with Spring Boot DevTools

## 🛠️ Spring Boot Features Covered

### Core Spring Boot Features
✅ **Auto-Configuration**
- Automatic configuration based on classpath dependencies
- Understanding `@SpringBootApplication` annotation
- Component scanning and bean registration

✅ **Spring Boot Starters**
- `spring-boot-starter-web` for web applications
- `spring-boot-starter-data-jpa` for data persistence
- `spring-boot-starter-batch` for batch processing
- `spring-boot-starter-test` for testing infrastructure

### Web Development
✅ **REST API Development**
- Building RESTful endpoints
- Request mapping and path variables
- HTTP methods (GET, POST, PUT, DELETE)
- Request and response handling

✅ **Spring Web MVC**
- Controller architecture
- Request/Response lifecycle
- Content negotiation
- Exception handling basics

### Data Persistence
✅ **Spring Data JPA**
- Entity modeling with JPA annotations
- Repository pattern implementation
- CRUD operations
- Custom query methods
- Database initialization

✅ **Multi-Database Support**
- H2 in-memory database for development
- MySQL connector for production
- PostgreSQL driver for enterprise use
- Database-specific configurations

### Configuration Management
✅ **Application Properties**
- `application.properties` configuration
- Environment-specific properties
- Profile-based configurations (`dev`, `prod`)
- Property injection with `@Value`

✅ **Spring Profiles**
- Profile activation strategies
- Environment-specific bean creation
- Configuration segregation

### Background Processing
✅ **Spring Batch**
- Batch job configuration
- Step-by-step processing
- Job scheduling and execution
- Batch monitoring

### Development Tools
✅ **Spring Boot DevTools**
- Automatic application restart
- Live reload capabilities
- Development-time optimizations
- Enhanced debugging experience

## 🚀 Getting Started

### Prerequisites
- **Java 17 or higher** - [Download OpenJDK](https://openjdk.java.net/)
- **Maven 3.6+** - [Installation Guide](https://maven.apache.org/install.html)
- **IDE** - IntelliJ IDEA, Eclipse, or VS Code recommended

### Quick Start

1. **Navigate to Phase 1 directory:**
   ```bash
   cd phase-1-basics
   ```

2. **Build the project:**
   ```bash
   mvn clean compile
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application:**
   - **Main Application**: http://localhost:8080
   - **H2 Database Console**: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:testdb`
     - Username: `sa`
     - Password: (leave blank)

### Alternative Run Methods

```bash
# Using Maven wrapper (if available)
./mvnw spring-boot:run

# Build and run JAR
mvn clean package
java -jar target/phase-1-basics-1.0.0.jar

# Run with specific profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev
java -jar target/phase-1-basics-1.0.0.jar --spring.profiles.active=prod
```

## 🧪 Testing the Application

### Running Tests
```bash
# Run all tests
mvn test

# Run tests with coverage
mvn test jacoco:report

# Run specific test class
mvn test -Dtest=Phase1BasicsApplicationTests
```

### Manual Testing

#### Health Check
```bash
# Check if application is running
curl http://localhost:8080/actuator/health
```

#### Database Operations
1. **Access H2 Console**: http://localhost:8080/h2-console
2. **Connect** with default settings
3. **Execute queries** to test JPA functionality

## 📁 Project Structure

```
phase-1-basics/
├── src/
│   ├── main/
│   │   ├── java/com/springboot/basics/
│   │   │   ├── Phase1BasicsApplication.java    # 🚀 Main application class
│   │   │   ├── controller/                     # 🎮 REST controllers
│   │   │   ├── entity/                         # 🏗️ JPA entities
│   │   │   ├── repository/                     # 🗄️ Data repositories
│   │   │   ├── service/                        # 🔧 Business logic
│   │   │   ├── config/                         # ⚙️ Configuration classes
│   │   │   └── batch/                          # 📊 Batch job configurations
│   │   └── resources/
│   │       ├── application.properties          # 🔧 Main configuration
│   │       ├── application-dev.properties      # 🛠️ Development config
│   │       ├── application-prod.properties     # 🚀 Production config
│   │       ├── data.sql                        # 📊 Sample data
│   │       └── schema.sql                      # 🗃️ Database schema
│   └── test/
│       └── java/                               # 🧪 Test classes
├── target/                                     # 📦 Build output
├── pom.xml                                     # 📋 Maven configuration
└── README.md                                   # 📖 This file
```

## 🔧 Configuration Guide

### Application Profiles

**Development Profile** (`application-dev.properties`):
```properties
# H2 Database with console enabled
spring.datasource.url=jdbc:h2:mem:devdb
spring.h2.console.enabled=true
logging.level.com.springboot=DEBUG
```

**Production Profile** (`application-prod.properties`):
```properties
# External database configuration
spring.datasource.url=jdbc:mysql://localhost:3306/proddb
spring.datasource.username=${DB_USERNAME:admin}
spring.datasource.password=${DB_PASSWORD:password}
```

### Database Configurations

**H2 (Default - In-Memory)**:
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

**MySQL**:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/springboot_basics
spring.datasource.username=root
spring.datasource.password=password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

**PostgreSQL**:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/springboot_basics
spring.datasource.username=postgres
spring.datasource.password=password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

## 🎓 Key Learning Points

### 1. **Auto-Configuration Magic**
Spring Boot automatically configures your application based on:
- Dependencies in classpath
- Existing configuration
- Property settings

### 2. **Starter Dependencies**
Starters provide pre-configured dependency sets:
- Reduces boilerplate configuration
- Ensures compatible versions
- Follows Spring Boot best practices

### 3. **Embedded Server**
- No need for external Tomcat/Jetty
- Simplified deployment model
- Easy containerization

### 4. **Profile-Based Configuration**
- Environment-specific settings
- Easy switching between configurations
- Production-ready patterns

### 5. **Spring Data JPA Benefits**
- Reduced boilerplate code
- Automatic query generation
- Repository pattern implementation

## 🔍 What's Next?

After mastering Phase 1, you're ready to move to:

**[Phase 2: Intermediate Features](../phase-2-intermediate/README.md)** ⚡
- JWT Authentication & Authorization
- Global Exception Handling
- Input Validation
- Application Monitoring
- Advanced Testing Strategies

## 📚 Additional Resources

- [Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Data JPA Guide](https://spring.io/guides/gs/accessing-data-jpa/)
- [Spring Boot Profiles](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.profiles)
- [Building REST Services](https://spring.io/guides/tutorials/rest/)

---

**Navigation:**
[🏠 Main Repository](../README.md) | **Next:** [Phase 2: Intermediate →](../phase-2-intermediate/README.md)
