# Phase 1 - Spring Boot Basics 🌱

Welcome to Phase 1 of your Spring Boot learning journey! This phase covers the fundamental concepts you need to get started with Spring Boot development.

## 🎯 Learning Objectives

By the end of this phase, you will:
- Create Spring Boot projects using Spring Initializr concepts
- Understand Maven and Gradle build tools
- Master core Spring Boot annotations
- Configure profiles for different environments
- Build REST APIs with proper mappings
- Handle path variables and request parameters
- Set up database connections (H2, MySQL, PostgreSQL)
- Use JPA Repository patterns effectively
- Leverage Spring Boot DevTools for development
- Implement scheduling and batch processing

## 📚 Topics Covered

### 1. Project Setup & Build Tools
- **Spring Initializr**: Understanding project structure and dependencies
- **Maven**: Build lifecycle, dependencies, plugins
- **Gradle**: Alternative build tool (optional)

### 2. Core Annotations
- `@SpringBootApplication`: Main application class
- `@Component`, `@Service`, `@Repository`: Stereotype annotations
- `@Autowired`: Dependency injection
- `@Value`: Property injection
- `@ConfigurationProperties`: External configuration

### 3. REST API Development
- `@RestController`: Creating REST controllers
- `@GetMapping`: Handle GET requests
- `@PostMapping`: Handle POST requests
- `@PutMapping`: Handle PUT requests
- `@DeleteMapping`: Handle DELETE requests
- `@PathVariable`: Extract path variables
- `@RequestParam`: Handle query parameters
- `@RequestBody`: Handle request body

### 4. Profiles & Configuration
- `application.properties`: Basic configuration
- Profile-specific properties (`application-{profile}.properties`)
- Environment variable injection
- Configuration precedence

### 5. Database Integration
- **H2**: In-memory database setup
- **MySQL**: Relational database connection
- **PostgreSQL**: Alternative relational database
- **JPA Configuration**: Entity mapping and relationships

### 6. Repository Patterns
- `JpaRepository`: Full JPA functionality
- `CrudRepository`: Basic CRUD operations
- Custom query methods
- Query annotations

### 7. Development Tools
- **Spring Boot DevTools**: Hot reloading and restart
- **Actuator**: Application monitoring (basic)
- **H2 Console**: Database inspection

### 8. Scheduling & Batch
- `@Scheduled`: Cron expressions and fixed delays
- **Spring Batch**: Basic batch job configuration
- Task scheduling configuration

## 🚀 Getting Started

### Prerequisites
- Java 17+ installed
- Maven 3.6+ or Gradle 7+
- IDE (IntelliJ IDEA, VS Code, or Eclipse)
- Basic Java knowledge

### Running the Application

1. **Navigate to Phase 1 directory**:
   ```bash
   cd phase-1-basics
   ```

2. **Run with Maven**:
   ```bash
   mvn spring-boot:run
   ```

3. **Or run with Java**:
   ```bash
   mvn clean package
   java -jar target/phase-1-basics-1.0.0.jar
   ```

4. **Access the application**:
   - Main application: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console
   - Actuator endpoints: http://localhost:8080/actuator

### Switching Profiles

```bash
# Development profile (default)
mvn spring-boot:run

# Production profile
mvn spring-boot:run -Dspring-boot.run.profiles=prod

# Or using environment variable
export SPRING_PROFILES_ACTIVE=prod
mvn spring-boot:run
```

## 📁 Project Structure

```
phase-1-basics/
├── src/
│   ├── main/
│   │   ├── java/com/springboot/basics/
│   │   │   ├── Phase1BasicsApplication.java    # Main application class
│   │   │   ├── controller/                     # REST controllers
│   │   │   ├── service/                       # Business logic
│   │   │   ├── repository/                    # Data access layer
│   │   │   ├── entity/                        # JPA entities
│   │   │   ├── config/                        # Configuration classes
│   │   │   └── scheduler/                     # Scheduled tasks
│   │   └── resources/
│   │       ├── application.properties         # Main configuration
│   │       ├── application-dev.properties     # Development profile
│   │       ├── application-prod.properties    # Production profile
│   │       └── data.sql                       # Initial data (optional)
│   └── test/
│       └── java/com/springboot/basics/        # Test classes
├── pom.xml                                    # Maven configuration
└── README.md                                  # This file
```

## 🎓 Learning Exercises

### Exercise 1: Basic REST API
Create a simple REST controller with all CRUD operations for a `User` entity.

### Exercise 2: Profile Configuration
Set up different database configurations for dev and prod profiles.

### Exercise 3: Repository Pattern
Implement custom query methods using JPA repository.

### Exercise 4: Scheduled Tasks
Create a scheduled task that runs every 30 seconds and logs a message.

### Exercise 5: Property Injection
Use `@Value` and `@ConfigurationProperties` to inject configuration values.

## 🔍 Testing Your Knowledge

- [ ] Can you create a new Spring Boot project from scratch?
- [ ] Do you understand the difference between `@Component`, `@Service`, and `@Repository`?
- [ ] Can you create REST endpoints with proper HTTP methods?
- [ ] Do you know how to handle path variables and request parameters?
- [ ] Can you configure different profiles for different environments?
- [ ] Do you understand JPA repository patterns?
- [ ] Can you set up database connections for H2, MySQL, and PostgreSQL?
- [ ] Do you know how to use Spring Boot DevTools for development?
- [ ] Can you create scheduled tasks with cron expressions?

## 📖 Additional Resources

- [Spring Boot Reference Documentation](https://spring.io/projects/spring-boot)
- [Spring Boot Guides](https://spring.io/guides)
- [Baeldung Spring Boot Tutorials](https://www.baeldung.com/spring-boot)

## ➡️ Next Phase

Once you've mastered these basics, proceed to [Phase 2 - Intermediate](../phase-2-intermediate/README.md) to learn about error handling, security, and testing.

---

**Happy Learning!** 🚀 Take your time with each concept and practice with the provided exercises.