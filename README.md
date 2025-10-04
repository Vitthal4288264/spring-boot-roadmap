# Spring Boot Learning Roadmap 🚀

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2+-green.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

> A comprehensive hands-on learning path for mastering Spring Boot, from basics to production-ready microservices architecture.

## 🎯 About This Repository

This repository provides a structured learning path for Spring Boot through four progressive phases. Each phase builds upon the previous one, covering essential concepts with practical, runnable examples.

**Perfect for:** Developers who want to learn Spring Boot systematically with hands-on practice.

## 📚 Learning Phases

### [Phase 1: Spring Boot Basics](./phase-1-basics/README.md) 🌱
**Foundation concepts and core features**
- Spring Boot fundamentals and auto-configuration
- REST API development with Spring Web
- Data persistence with Spring Data JPA
- Multiple database configurations (H2, MySQL, PostgreSQL)
- Application profiles and configuration management
- Spring Batch for background processing
- Development tools and hot reload

**Technologies:** Spring Boot, Spring Web, Spring Data JPA, H2 Database, Spring Batch

---

### [Phase 2: Intermediate Features](./phase-2-intermediate/README.md) ⚡
**Security, validation, and production-ready features**
- JWT-based authentication and authorization
- Global exception handling with `@ControllerAdvice`
- Input validation and custom error responses
- Role-based security with Spring Security
- API versioning and HATEOAS
- Application monitoring with Spring Boot Actuator
- Comprehensive testing strategies

**Technologies:** Spring Security, JWT, Bean Validation, Spring Boot Actuator, JUnit 5, Mockito

---

### [Phase 3: Advanced Spring Cloud](./phase-3-advanced/README.md) ☁️
**Cloud-native patterns and Spring Cloud ecosystem**
- Service discovery with Eureka Server
- API Gateway with Spring Cloud Gateway
- Centralized configuration with Spring Cloud Config
- Advanced profiles and environment-specific configurations
- Circuit breakers and resilience patterns
- Load balancing and service routing

**Technologies:** Spring Cloud, Eureka, Spring Cloud Gateway, Spring Cloud Config

---

### [Phase 4: Microservices Architecture](./phase-4-microservices/README.md) 🏗️
**Production-ready distributed systems**
- Inter-service communication patterns
- REST-based communication with Feign Client
- Resilience patterns with Resilience4j
- Distributed tracing and monitoring
- Event-driven architecture
- Microservices deployment strategies

**Technologies:** Feign Client, Resilience4j, Distributed Tracing, Message Queues

## 🚀 Quick Start

### Prerequisites
- **Java 17+** - [Download OpenJDK](https://openjdk.java.net/)
- **Maven 3.6+** - [Installation Guide](https://maven.apache.org/install.html)
- **IDE** - IntelliJ IDEA, Eclipse, or VS Code
- **Git** - For cloning the repository

### Getting Started

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Vitthal4288264/spring-boot-roadmap.git
   cd spring-boot-roadmap
   ```

2. **Start with Phase 1:**
   ```bash
   cd phase-1-basics
   mvn spring-boot:run
   ```

3. **Access the application:**
   - Application: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console

4. **Follow the learning path:**
   - Complete each phase in order
   - Read the phase-specific README files
   - Run and experiment with the code
   - Build upon previous phase learnings

## 📁 Repository Structure

```
spring-boot-roadmap/
├── phase-1-basics/                 # 🌱 Spring Boot fundamentals
│   ├── src/main/java/
│   ├── src/main/resources/
│   ├── pom.xml
│   └── README.md
├── phase-2-intermediate/           # ⚡ Security and validation
│   ├── src/main/java/
│   ├── src/main/resources/
│   ├── pom.xml
│   └── README.md
├── phase-3-advanced/               # ☁️ Spring Cloud ecosystem
│   ├── eureka-server/
│   ├── api-gateway/
│   ├── config-server/
│   ├── pom.xml
│   └── README.md
├── phase-4-microservices/          # 🏗️ Distributed architecture
│   ├── order-service/
│   ├── product-service/
│   ├── user-service/
│   ├── pom.xml
│   └── README.md
├── resources/                      # 📚 Learning materials
│   └── learning-resources.md
└── README.md                       # 📖 This file
```

## 🛠️ Build & Run All Phases

### Individual Phase Commands
```bash
# Phase 1 - Basics
cd phase-1-basics && mvn clean spring-boot:run

# Phase 2 - Intermediate
cd phase-2-intermediate && mvn clean spring-boot:run

# Phase 3 - Advanced (Multi-module)
cd phase-3-advanced && mvn clean install
cd eureka-server && mvn spring-boot:run

# Phase 4 - Microservices (Multiple services)
cd phase-4-microservices && mvn clean install
# Run each service in separate terminals
```

### Testing
```bash
# Run tests for all phases
find . -name "pom.xml" -execdir mvn test \;

# Run tests for specific phase
cd phase-2-intermediate && mvn test
```

## 🎓 Learning Path Recommendations

### For Beginners
1. **Start with Phase 1** - Master the fundamentals
2. **Complete all examples** in each phase
3. **Experiment with configurations** and settings
4. **Read Spring Boot documentation** alongside practice

### For Intermediate Developers
1. **Focus on Phases 2-3** if familiar with basics
2. **Pay attention to production patterns** in Phase 2
3. **Understand cloud-native concepts** in Phase 3

### For Advanced Developers
1. **Jump to Phase 4** for microservices patterns
2. **Study distributed system concepts**
3. **Focus on production deployment strategies**

## 📖 Additional Resources

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Cloud Documentation](https://docs.spring.io/spring-cloud/docs/current/reference/html/)
- [Learning Resources](./resources/learning-resources.md) - Curated list of tutorials and guides
- [Spring Boot Guides](https://spring.io/guides) - Official Spring guides

## 🤝 Contributing

Contributions are welcome! Please feel free to submit issues, improvements, or additional examples.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Srisha Vitthal P**
- GitHub: [@Vitthal4288264](https://github.com/Vitthal4288264)
- LinkedIn: [Connect with me](https://linkedin.com/in/vitthal-srisha)

---

⭐ **If this repository helped you learn Spring Boot, please give it a star!** ⭐
