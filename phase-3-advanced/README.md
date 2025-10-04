# Phase 3: Advanced Spring Cloud ☁️

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2+-green.svg)](https://spring.io/projects/spring-boot)
[![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2023.0+-blue.svg)](https://spring.io/projects/spring-cloud)
[![Eureka](https://img.shields.io/badge/Service%20Discovery-Eureka-purple.svg)](https://cloud.spring.io/spring-cloud-netflix/)

> Master cloud-native patterns and Spring Cloud ecosystem for building scalable, distributed applications with service discovery, API gateways, and centralized configuration.

## 🎯 Learning Objectives

By completing this phase, you will understand:
- **Spring Cloud ecosystem** and cloud-native patterns
- **Service discovery** with Eureka Server and Client
- **API Gateway patterns** with Spring Cloud Gateway
- **Centralized configuration** with Spring Cloud Config
- **Advanced profiles** and environment-specific configurations
- **Load balancing** and service routing
- **Circuit breakers** and resilience patterns
- **Distributed system fundamentals**

## 🛠️ Spring Cloud Features Covered

### Service Discovery
✅ **Eureka Server**
- Service registry setup and configuration
- High availability and clustering
- Service health monitoring
- Dashboard and management UI

✅ **Eureka Client**
- Service registration and discovery
- Load balancing with Ribbon (Legacy) / Spring Cloud LoadBalancer
- Service instance metadata
- Health check integration

### API Gateway
✅ **Spring Cloud Gateway**
- Route configuration and predicates
- Request/response filtering
- Rate limiting and throttling
- Authentication and authorization integration
- Load balancing and circuit breaker integration

### Configuration Management
✅ **Spring Cloud Config Server**
- Centralized configuration repository
- Environment-specific configurations
- Configuration versioning with Git
- Encryption and decryption
- Configuration refresh without restart

✅ **Spring Cloud Config Client**
- Remote configuration fetching
- Profile-based configuration
- Configuration change notifications
- Fallback mechanisms

### Advanced Configuration
✅ **Enhanced Profiles**
- Multi-environment profile strategies
- Conditional bean creation
- Profile-specific component activation
- Environment-based feature toggles

### Resilience Patterns
✅ **Circuit Breaker Preparation**
- Understanding failure patterns
- Timeout and retry configurations
- Fallback mechanisms
- Health indicators and monitoring

## 🚀 Getting Started

### Prerequisites
- **Java 17 or higher** - [Download OpenJDK](https://openjdk.java.net/)
- **Maven 3.6+** - [Installation Guide](https://maven.apache.org/install.html)
- **IDE** - IntelliJ IDEA, Eclipse, or VS Code recommended
- **Git** - For configuration repository management
- **Completion of Phase 2** - Understanding of Spring Boot fundamentals

### Multi-Module Project Structure

This phase uses a multi-module Maven project structure:

```
phase-3-advanced/
├── pom.xml                          # Parent POM
├── eureka-server/                   # Service Discovery
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
├── api-gateway/                     # API Gateway
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
├── config-server/                   # Configuration Server
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
├── sample-service/                  # Sample microservice
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
└── README.md
```

### Quick Start

1. **Navigate to Phase 3 directory:**
   ```bash
   cd phase-3-advanced
   ```

2. **Build all modules:**
   ```bash
   mvn clean install
   ```

3. **Start services in order:**

   **Terminal 1 - Eureka Server (Service Discovery):**
   ```bash
   cd eureka-server
   mvn spring-boot:run
   ```
   Wait until Eureka Server is fully started (usually 30-60 seconds)

   **Terminal 2 - Config Server (Optional):**
   ```bash
   cd config-server
   mvn spring-boot:run
   ```

   **Terminal 3 - Sample Service:**
   ```bash
   cd sample-service
   mvn spring-boot:run
   ```

   **Terminal 4 - API Gateway:**
   ```bash
   cd api-gateway
   mvn spring-boot:run
   ```

4. **Access the services:**
   - **Eureka Dashboard**: http://localhost:8761
   - **API Gateway**: http://localhost:8080
   - **Sample Service** (via Gateway): http://localhost:8080/sample-service/health
   - **Sample Service** (Direct): http://localhost:8081/health
   - **Config Server**: http://localhost:8888

### Alternative Startup Scripts

**For Windows (.bat):**
```batch
@echo off
echo Starting Phase 3 Services...

start "Eureka Server" cmd /k "cd eureka-server && mvn spring-boot:run"
timeout /t 60
start "Config Server" cmd /k "cd config-server && mvn spring-boot:run"
timeout /t 30
start "Sample Service" cmd /k "cd sample-service && mvn spring-boot:run"
timeout /t 30
start "API Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"
```

**For Linux/Mac (.sh):**
```bash
#!/bin/bash
echo "Starting Phase 3 Services..."

# Start Eureka Server
gnome-terminal -- bash -c "cd eureka-server && mvn spring-boot:run; exec bash"
sleep 60

# Start Config Server
gnome-terminal -- bash -c "cd config-server && mvn spring-boot:run; exec bash"
sleep 30

# Start Sample Service
gnome-terminal -- bash -c "cd sample-service && mvn spring-boot:run; exec bash"
sleep 30

# Start API Gateway
gnome-terminal -- bash -c "cd api-gateway && mvn spring-boot:run; exec bash"
```

## 🧪 Testing the Cloud Architecture

### Service Discovery Testing

1. **Check Eureka Dashboard:**
   - Visit: http://localhost:8761
   - Verify all services are registered
   - Check service health and instances

2. **Service Registration Verification:**
   ```bash
   # Check registered services via API
   curl http://localhost:8761/eureka/apps
   
   # Check specific service
   curl http://localhost:8761/eureka/apps/SAMPLE-SERVICE
   ```

### API Gateway Testing

1. **Direct Service Access:**
   ```bash
   # Access service directly
   curl http://localhost:8081/health
   ```

2. **Access via Gateway:**
   ```bash
   # Access same service through gateway
   curl http://localhost:8080/sample-service/health
   ```

3. **Gateway Route Testing:**
   ```bash
   # Test load balancing (if multiple instances)
   for i in {1..10}; do curl http://localhost:8080/sample-service/info; done
   ```

### Configuration Server Testing

1. **Fetch Configuration:**
   ```bash
   # Get configuration for sample-service in default profile
   curl http://localhost:8888/sample-service/default
   
   # Get configuration for specific profile
   curl http://localhost:8888/sample-service/dev
   ```

2. **Configuration Refresh:**
   ```bash
   # Refresh configuration without restart
   curl -X POST http://localhost:8081/actuator/refresh
   ```

## 📁 Module Details

### Eureka Server (`eureka-server`)
**Port:** 8761

**Key Features:**
- Service registry and discovery
- High availability support
- Health monitoring dashboard
- Service metadata management

**Configuration Highlights:**
```properties
server.port=8761
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
eureka.server.enable-self-preservation=false
```

### API Gateway (`api-gateway`)
**Port:** 8080

**Key Features:**
- Request routing and filtering
- Load balancing
- Rate limiting
- Authentication integration

**Route Configuration Example:**
```yaml
spring:
  cloud:
    gateway:
      routes:
        - id: sample-service
          uri: lb://sample-service
          predicates:
            - Path=/sample-service/**
          filters:
            - StripPrefix=1
```

### Config Server (`config-server`)
**Port:** 8888

**Key Features:**
- Centralized configuration management
- Git-based configuration storage
- Environment-specific configurations
- Configuration encryption

### Sample Service (`sample-service`)
**Port:** 8081

**Key Features:**
- Eureka client registration
- Config server integration
- Actuator endpoints
- Profile-based configuration

## 📈 Scaling and Load Balancing

### Running Multiple Service Instances

1. **Start multiple instances of sample-service:**
   ```bash
   # Terminal 1 - Instance 1 (default port 8081)
   cd sample-service && mvn spring-boot:run
   
   # Terminal 2 - Instance 2 (port 8082)
   cd sample-service && mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8082
   
   # Terminal 3 - Instance 3 (port 8083)
   cd sample-service && mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8083
   ```

2. **Verify load balancing:**
   ```bash
   # Multiple requests should distribute across instances
   for i in {1..10}; do curl http://localhost:8080/sample-service/instance-info; done
   ```

## 🎓 Key Learning Points

### 1. **Service Discovery Benefits**
- Dynamic service registration and discovery
- Automatic load balancing
- Health monitoring and failover
- Service mesh foundation

### 2. **API Gateway Advantages**
- Centralized routing and filtering
- Cross-cutting concerns (auth, logging, rate limiting)
- Protocol translation
- API versioning support

### 3. **Configuration Management**
- Centralized configuration eliminates configuration drift
- Environment-specific configurations
- Dynamic configuration updates
- Configuration versioning and rollback

### 4. **Cloud-Native Patterns**
- Twelve-factor app principles
- Horizontal scaling patterns
- Failure resilience
- Observability and monitoring

### 5. **Distributed System Challenges**
- Network latency and failures
- Data consistency
- Service communication patterns
- Monitoring and debugging

## 🔍 What's Next?

After mastering Phase 3, you're ready to move to:

**[Phase 4: Microservices Architecture](../phase-4-microservices/README.md)** 🏗️
- Advanced inter-service communication patterns
- Resilience patterns with Resilience4j
- Distributed tracing and monitoring
- Event-driven architecture
- Production deployment strategies

## 🚧 Current Status

### Implemented Features ✅
- Eureka Server setup and configuration
- Basic service registration and discovery
- Multi-module project structure
- Documentation and examples

### In Development 🔄
- API Gateway implementation
- Config Server setup
- Sample microservice
- Advanced configuration examples
- Load balancing demonstrations

### Planned Features 📋
- Circuit breaker integration
- Distributed tracing setup
- Security integration
- Docker containerization
- Kubernetes deployment examples

## 📚 Additional Resources

- [Spring Cloud Documentation](https://docs.spring.io/spring-cloud/docs/current/reference/html/)
- [Eureka Service Discovery](https://cloud.spring.io/spring-cloud-netflix/multi/multi_spring-cloud-eureka-server.html)
- [Spring Cloud Gateway](https://docs.spring.io/spring-cloud-gateway/docs/current/reference/html/)
- [Spring Cloud Config](https://docs.spring.io/spring-cloud-config/docs/current/reference/html/)
- [Microservices Patterns](https://microservices.io/patterns/)

---

**Navigation:**
[🏠 Main Repository](../README.md) | **Previous:** [← Phase 2: Intermediate](../phase-2-intermediate/README.md) | **Next:** [Phase 4: Microservices →](../phase-4-microservices/README.md)
