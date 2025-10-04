# Phase 4: Production Microservices Architecture 🏗️

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2+-green.svg)](https://spring.io/projects/spring-boot)
[![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2023.0+-blue.svg)](https://spring.io/projects/spring-cloud)
[![Resilience4j](https://img.shields.io/badge/Resilience4j-2.0+-yellow.svg)](https://resilience4j.readme.io/)
[![Docker](https://img.shields.io/badge/Docker-Containerization-blue.svg)](https://www.docker.com/)

> Build production-ready distributed microservices architecture with advanced communication patterns, resilience mechanisms, distributed tracing, and comprehensive monitoring.

## 🎯 Learning Objectives

By completing this phase, you will master:
- **Advanced inter-service communication** patterns and best practices
- **Resilience patterns** with Resilience4j (Circuit Breaker, Retry, Bulkhead)
- **Distributed tracing and monitoring** with Zipkin/Jaeger and Micrometer
- **Event-driven architecture** with message queues and event sourcing
- **Data consistency patterns** in distributed systems
- **Production deployment** strategies and containerization
- **Observability and monitoring** for microservices
- **Security patterns** in distributed architectures

## 🛠️ Advanced Microservices Features

### Inter-Service Communication
✅ **Synchronous Communication**
- RESTful APIs with OpenFeign clients
- HTTP client configuration and connection pooling
- Request/response timeout management
- Error handling and fallback mechanisms

✅ **Asynchronous Communication**
- Message-driven architecture with RabbitMQ/Kafka
- Event sourcing and CQRS patterns
- Pub/Sub messaging patterns
- Dead letter queues and message retry policies

### Resilience & Fault Tolerance
✅ **Circuit Breaker Pattern**
- Automatic failure detection and circuit opening
- Fallback mechanisms and graceful degradation
- Circuit state monitoring and metrics
- Custom failure predicates and recovery strategies

✅ **Retry Mechanisms**
- Exponential backoff and jitter
- Retry policies and maximum attempts
- Conditional retry based on exception types
- Retry metrics and monitoring

✅ **Bulkhead Pattern**
- Thread pool isolation
- Semaphore-based isolation
- Resource compartmentalization
- Performance isolation between services

✅ **Rate Limiting & Time Limiting**
- Request rate limiting per service
- Time-based request limiting
- Global and per-user rate limits
- Custom rate limiting strategies

### Distributed Tracing & Monitoring
✅ **Distributed Tracing**
- Request correlation across services
- Trace collection with Zipkin/Jaeger
- Span creation and propagation
- Performance bottleneck identification

✅ **Metrics & Monitoring**
- Custom metrics with Micrometer
- Prometheus integration
- Grafana dashboards
- Alert configuration and notification

✅ **Health Checks & Observability**
- Custom health indicators
- Readiness and liveness probes
- Service mesh observability
- Log aggregation and correlation

### Data Management Patterns
✅ **Database per Service**
- Service-specific data stores
- Data synchronization strategies
- Transaction management across services
- Data consistency patterns

✅ **Event Sourcing & CQRS**
- Event store implementation
- Command and query separation
- Event replay and projection building
- Snapshot creation and management

### Security in Microservices
✅ **Service-to-Service Security**
- JWT token propagation
- OAuth 2.0 and OpenID Connect
- Mutual TLS (mTLS) authentication
- API key management and rotation

✅ **Security Patterns**
- Zero-trust architecture
- Service mesh security
- Secrets management
- Audit logging and compliance

## 🏗️ Architecture Overview

This phase implements a complete e-commerce microservices system:

```
🌐 API Gateway (Port: 8080)
    │
    ├── 📦 Order Service (Port: 8081)
    │   ├── PostgreSQL Database
    │   ├── Redis Cache
    │   └── RabbitMQ Producer
    │
    ├── 💰 Payment Service (Port: 8082)
    │   ├── MySQL Database
    │   └── External Payment Gateway
    │
    ├── 📦 Inventory Service (Port: 8083)
    │   ├── MongoDB Database
    │   └── RabbitMQ Consumer
    │
    ├── 📨 Notification Service (Port: 8084)
    │   ├── Email Service Integration
    │   ├── SMS Service Integration
    │   └── Push Notification Service
    │
    └── 📈 Analytics Service (Port: 8085)
        ├── ClickHouse Database
        └── Event Stream Processing

🔍 Supporting Infrastructure:
├── 🏢 Eureka Server (Service Discovery)
├── 🎩 Config Server (Configuration Management)
├── 🔍 Zipkin (Distributed Tracing)
├── 📈 Prometheus (Metrics Collection)
├── 📊 Grafana (Monitoring Dashboards)
└── 🐇 RabbitMQ (Message Broker)
```

## 🚀 Getting Started

### Prerequisites
- **Java 17+** - [Download OpenJDK](https://openjdk.java.net/)
- **Maven 3.6+** - [Installation Guide](https://maven.apache.org/install.html)
- **Docker & Docker Compose** - [Docker Installation](https://docs.docker.com/get-docker/)
- **IDE** - IntelliJ IDEA, Eclipse, or VS Code recommended
- **Completion of Phases 1-3** - Understanding of Spring Boot and Spring Cloud

### Project Structure

```
phase-4-microservices/
├── docker-compose.yml              # Infrastructure services
├── pom.xml                        # Parent POM
│
├── infrastructure/                # Supporting services
│   ├── eureka-server/
│   ├── api-gateway/
│   ├── config-server/
│   └── zipkin-server/
│
├── core-services/                 # Business services
│   ├── order-service/
│   ├── payment-service/
│   ├── inventory-service/
│   ├── notification-service/
│   └── analytics-service/
│
├── shared-libraries/              # Common components
│   ├── common-dto/
│   ├── common-security/
│   ├── common-monitoring/
│   └── common-messaging/
│
├── scripts/                       # Deployment scripts
│   ├── start-infrastructure.sh
│   ├── start-services.sh
│   └── monitoring-setup.sh
│
└── k8s/                          # Kubernetes manifests
    ├── namespaces/
    ├── services/
    ├── deployments/
    └── ingress/
```

### Quick Start

#### Option 1: Docker Compose (Recommended for beginners)

1. **Navigate to Phase 4 directory:**
   ```bash
   cd phase-4-microservices
   ```

2. **Start infrastructure services:**
   ```bash
   docker-compose up -d postgres mysql mongodb redis rabbitmq zipkin prometheus grafana
   ```

3. **Build all services:**
   ```bash
   mvn clean install -DskipTests
   ```

4. **Start microservices:**
   ```bash
   # Infrastructure services
   ./scripts/start-infrastructure.sh
   
   # Core business services
   ./scripts/start-services.sh
   ```

#### Option 2: Manual Startup (For learning)

1. **Start supporting infrastructure:**
   ```bash
   # Terminal 1 - Eureka Server
   cd infrastructure/eureka-server && mvn spring-boot:run
   
   # Terminal 2 - Config Server
   cd infrastructure/config-server && mvn spring-boot:run
   
   # Terminal 3 - API Gateway
   cd infrastructure/api-gateway && mvn spring-boot:run
   ```

2. **Start core services:**
   ```bash
   # Terminal 4 - Order Service
   cd core-services/order-service && mvn spring-boot:run
   
   # Terminal 5 - Payment Service
   cd core-services/payment-service && mvn spring-boot:run
   
   # Terminal 6 - Inventory Service
   cd core-services/inventory-service && mvn spring-boot:run
   
   # Terminal 7 - Notification Service
   cd core-services/notification-service && mvn spring-boot:run
   
   # Terminal 8 - Analytics Service
   cd core-services/analytics-service && mvn spring-boot:run
   ```

3. **Access the system:**
   - **API Gateway**: http://localhost:8080
   - **Eureka Dashboard**: http://localhost:8761
   - **Zipkin Tracing**: http://localhost:9411
   - **Grafana Dashboards**: http://localhost:3000 (admin/admin)
   - **Prometheus Metrics**: http://localhost:9090

## 🧪 Testing the Microservices Architecture

### End-to-End Order Flow Testing

1. **Create a complete order:**
   ```bash
   # Create order (triggers payment, inventory check, and notifications)
   curl -X POST http://localhost:8080/orders \
     -H "Content-Type: application/json" \
     -d '{
       "customerId": "customer-123",
       "items": [
         {"productId": "product-456", "quantity": 2, "price": 29.99},
         {"productId": "product-789", "quantity": 1, "price": 49.99}
       ],
       "totalAmount": 109.97
     }'
   ```

2. **Track order status:**
   ```bash
   # Get order details
   curl http://localhost:8080/orders/{orderId}
   
   # Check order status updates
   curl http://localhost:8080/orders/{orderId}/status
   ```

3. **Verify distributed operations:**
   ```bash
   # Check payment status
   curl http://localhost:8080/payments/order/{orderId}
   
   # Verify inventory updates
   curl http://localhost:8080/inventory/product/{productId}
   
   # Check notification history
   curl http://localhost:8080/notifications/customer/{customerId}
   ```

### Resilience Testing

1. **Circuit breaker testing:**
   ```bash
   # Generate multiple requests to trigger circuit breaker
   for i in {1..20}; do
     curl http://localhost:8080/orders/$i/status
     sleep 0.1
   done
   ```

2. **Service failure simulation:**
   ```bash
   # Stop payment service to test fallback
   docker-compose stop payment-service
   
   # Attempt order creation (should use fallback)
   curl -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d '{...}'
   
   # Restart service
   docker-compose start payment-service
   ```

### Performance and Load Testing

1. **Load testing with Apache Bench:**
   ```bash
   # Test API Gateway performance
   ab -n 1000 -c 10 http://localhost:8080/orders/health
   
   # Test order creation performance
   ab -n 100 -c 5 -p order-payload.json -T application/json http://localhost:8080/orders
   ```

2. **Distributed tracing analysis:**
   ```bash
   # Generate traced requests
   for i in {1..50}; do
     curl -H "X-Trace-Id: test-trace-$i" http://localhost:8080/orders/1
   done
   
   # Analyze traces in Zipkin: http://localhost:9411
   ```

## 📈 Monitoring and Observability

### Metrics Dashboard

Grafana dashboards are pre-configured for:
- **Service Health**: Uptime, response times, error rates
- **Business Metrics**: Orders per second, revenue, conversion rates
- **Infrastructure**: CPU, memory, database connections
- **Messaging**: Queue depths, message processing rates

### Custom Metrics Examples

```java
// In OrderService
@Timed(name = "order.creation.time", description = "Time taken to create order")
@Counted(name = "order.creation.count", description = "Number of orders created")
public Order createOrder(OrderRequest request) {
    // Order creation logic
}

// Custom gauge for queue depth
@EventListener
public void onQueueDepthChange(QueueDepthEvent event) {
    Gauge.builder("queue.depth")
         .tag("queue", event.getQueueName())
         .register(meterRegistry)
         .set(event.getDepth());
}
```

### Alerting Rules

Prometheus alerting rules are configured for:
- High error rates (> 5%)
- Slow response times (> 2s)
- Service downtime
- High memory usage (> 80%)
- Queue backlog (> 1000 messages)

## 🔒 Security Implementation

### Service-to-Service Authentication

```yaml
# JWT configuration in application.yml
security:
  jwt:
    secret: ${JWT_SECRET:your-secret-key}
    expiration: 3600000
  oauth2:
    client:
      registration:
        gateway:
          client-id: gateway-client
          client-secret: ${GATEWAY_SECRET}
          scope: microservice
```

### API Security Testing

```bash
# Get JWT token
TOKEN=$(curl -s -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password"}' | jq -r '.token')

# Use token for authenticated requests
curl -H "Authorization: Bearer $TOKEN" http://localhost:8080/orders
```

## 🛯 Deployment Strategies

### Docker Deployment

```bash
# Build all service images
docker-compose build

# Deploy with production configuration
docker-compose -f docker-compose.yml -f docker-compose.prod.yml up -d

# Scale services
docker-compose up -d --scale order-service=3 --scale payment-service=2
```

### Kubernetes Deployment

```bash
# Create namespace
kubectl create namespace microservices-prod

# Deploy infrastructure
kubectl apply -f k8s/infrastructure/

# Deploy services
kubectl apply -f k8s/services/

# Check deployment status
kubectl get pods -n microservices-prod
```

## 🎓 Advanced Learning Topics

### 1. **Distributed Data Patterns**
- Saga pattern for distributed transactions
- Event sourcing implementation
- CQRS with read/write separation
- Data synchronization strategies

### 2. **Advanced Messaging Patterns**
- Message deduplication
- Poison message handling
- Message ordering guarantees
- Transactional messaging

### 3. **Service Mesh Integration**
- Istio service mesh setup
- Traffic management
- Security policies
- Observability features

### 4. **Chaos Engineering**
- Chaos Monkey integration
- Failure injection testing
- Disaster recovery procedures
- System resilience validation

### 5. **Performance Optimization**
- Connection pooling strategies
- Caching layers (L1/L2 cache)
- Database query optimization
- Async processing patterns

## 🔍 What's Next?

After mastering Phase 4, consider exploring:

- **Container Orchestration**: Advanced Kubernetes patterns
- **Service Mesh**: Istio, Linkerd, or Consul Connect
- **Event Streaming**: Apache Kafka and stream processing
- **Serverless Architecture**: Spring Cloud Function
- **Multi-Cloud Deployment**: AWS, Azure, GCP strategies

## 🚧 Current Implementation Status

### Completed Features ✅
- Multi-service architecture design
- Docker Compose infrastructure setup
- Basic service implementations
- Inter-service communication patterns
- Documentation and examples

### In Progress 🔄
- Resilience4j integration
- Distributed tracing implementation
- Comprehensive monitoring setup
- Security implementation
- Performance testing suite

### Planned Features 📋
- Kubernetes deployment manifests
- Service mesh integration
- Advanced data patterns
- Chaos engineering setup
- Production hardening guides

## 📚 Additional Resources

### Essential Reading
- [Microservices Patterns](https://microservices.io/patterns/) by Chris Richardson
- [Building Microservices](https://samnewman.io/books/building_microservices/) by Sam Newman
- [Spring Cloud Documentation](https://docs.spring.io/spring-cloud/docs/current/reference/html/)
- [Resilience4j Documentation](https://resilience4j.readme.io/)

### Tools and Technologies
- [Docker Documentation](https://docs.docker.com/)
- [Kubernetes Documentation](https://kubernetes.io/docs/)
- [Prometheus Monitoring](https://prometheus.io/docs/)
- [Grafana Dashboards](https://grafana.com/docs/)
- [Zipkin Tracing](https://zipkin.io/)

### Community Resources
- [Spring Boot Microservices Examples](https://github.com/spring-projects/spring-boot)
- [Microservices Architecture Patterns](https://github.com/microservices-patterns)
- [Cloud Native Computing Foundation](https://www.cncf.io/)

---

**Navigation:**
[🏠 Main Repository](../README.md) | **Previous:** [← Phase 3: Advanced](../phase-3-advanced/README.md) | **Start Over:** [Phase 1: Basics →](../phase-1-basics/README.md)
