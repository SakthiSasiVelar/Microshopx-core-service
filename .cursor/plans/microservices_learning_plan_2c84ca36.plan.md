---
name: Microservices Learning Plan
overview: A structured 15+ week plan to convert the MicroShopX monolithic toy store application into a microservices architecture, progressing from essential foundations to expert-level Kubernetes deployment. Uses mono-repo approach with single shared database for learning.
todos:
  - id: tier1-week1
    content: "Week 1: Docker basics, project structure, Auth Service creation and dockerization"
    status: in_progress
  - id: tier1-week2
    content: "Week 2: Create Eureka Server and API Gateway with JWT filter"
    status: pending
    dependencies:
      - tier1-week1
  - id: tier1-week3-4
    content: "Week 3-4: Create Product and Order services with Feign clients"
    status: pending
    dependencies:
      - tier1-week2
  - id: tier1-week5
    content: "Week 5: Extract Product, Order, and Cart services with Feign clients"
    status: pending
    dependencies:
      - tier1-week3-4
  - id: tier2-week6-7
    content: "Week 6-7: Set up Kafka, create event producers/consumers"
    status: pending
    dependencies:
      - tier1-week5
  - id: tier2-week8
    content: "Week 8: Add Circuit Breaker (Resilience4j) and Saga pattern"
    status: pending
    dependencies:
      - tier2-week6-7
  - id: tier2-week9-10
    content: "Week 9-10: Add observability (Zipkin, Prometheus, Grafana) and basic AWS deployment"
    status: pending
    dependencies:
      - tier2-week8
  - id: tier3-week11-12
    content: "Week 11-12: Create Media Service with S3 multipart upload"
    status: pending
    dependencies:
      - tier2-week9-10
  - id: tier3-week13-14
    content: "Week 13-14: Create Search Service with Elasticsearch and implement CQRS"
    status: pending
    dependencies:
      - tier3-week11-12
  - id: tier4-week15-17
    content: "Week 15-17: Migrate to Kubernetes (EKS)"
    status: pending
    dependencies:
      - tier3-week13-14
  - id: tier4-week18-20
    content: "Week 18-20: Add Istio service mesh and ArgoCD GitOps"
    status: pending
    dependencies:
      - tier4-week15-17
---

# MicroShopX Microservices Transformation Plan

## Current State

Your existing monolith at [`src/main/java/com/example/Microshopx_core_service/`](src/main/java/com/example/Microshopx_core_service/) contains:

- **Entities:** User, Toy, Order, OrderItem, CartItem, Review, Category, Brand, Coupon
- **Services:** AuthService, ToyService, OrderService, CartItemService, PaymentService, etc.
- **Stack:** Spring Boot 3.2, MySQL, JWT, Stripe

---

## Target Architecture

```mermaid
flowchart TB
    subgraph clients [Clients]
        Frontend[React Frontend]
    end
    
    subgraph gateway [API Layer]
        APIGateway[API Gateway :8080]
    end
    
    subgraph discovery [Discovery]
        Eureka[Eureka Server :8761]
    end
    
    subgraph tier1 [Tier 1: Core Services]
        AuthSvc[Auth Service :8081]
        ProductSvc[Product Service :8082]
        OrderSvc[Order Service :8083]
        CartSvc[Cart Service :8084]
    end
    
    subgraph tier2 [Tier 2: Supporting Services]
        InventorySvc[Inventory Service]
        PaymentSvc[Payment Service]
        NotificationSvc[Notification Service]
    end
    
    subgraph messaging [Messaging]
        Kafka[Apache Kafka]
    end
    
    subgraph databases [Single Database for Learning]
        MySQL[(MySQL toyStoreDb)]
        Redis[(Redis Cache)]
    end
    
    Frontend --> APIGateway
    APIGateway --> AuthSvc
    APIGateway --> ProductSvc
    APIGateway --> OrderSvc
    APIGateway --> CartSvc
    
    AuthSvc --> Eureka
    ProductSvc --> Eureka
    OrderSvc --> Eureka
    CartSvc --> Eureka
    
    OrderSvc --> Kafka
    InventorySvc --> Kafka
    PaymentSvc --> Kafka
    NotificationSvc --> Kafka
    
    AuthSvc --> MySQL
    ProductSvc --> MySQL
    OrderSvc --> MySQL
    CartSvc --> Redis
```

**Note:** Using single shared database (toyStoreDb) for learning simplicity. In production, each service would have its own database.

---

## Execution Plan

### TIER 1: Essential Foundations (Week 1-5)

#### Week 1: Auth Service First Approach (Revised)

**Approach:** Create Auth Service first, then dockerize. Single shared database (toyStoreDb) for learning simplicity.

| Day | Task | Deliverable |

|-----|------|-------------|

| 1 | Install Docker Desktop, learn basic commands | Docker running, understand containers |

| 2 | Create multi-module Gradle project structure | Project skeleton with all folders |

| 3 | Create shared libraries (common-dto, common-exceptions) | Reusable DTOs and exceptions |

| 4 | Create Auth Service, copy code from monolith, run locally | Auth Service running on :8091 |

| 5 | Create Dockerfile and docker-compose, run in containers | Auth + MySQL in Docker |

**Day 1: Docker Basics**

- Install Docker Desktop
- Verify: `docker --version`, `docker run hello-world`
- Practice: Run MySQL in Docker
- Learn: `docker ps`, `docker logs`, `docker stop`, `docker rm`

**Day 2: Project Structure**

```
microshopx-microservices/
├── infrastructure/
│   ├── api-gateway/
│   ├── service-discovery/
│   └── docker/
│       └── docker-compose.yml
├── services/
│   ├── auth-service/          <-- Start here
│   ├── product-service/
│   ├── order-service/
│   └── cart-service/
├── shared/
│   ├── common-dto/
│   ├── common-events/
│   └── common-exceptions/
├── settings.gradle
└── build.gradle
```

**Day 3: Shared Libraries**

- Create `common-dto`: UserResponse, ValidateTokenResponse, LoginRequest, LoginResponse
- Create `common-exceptions`: BaseException, ResourceNotFoundException, ErrorResponse

**Day 4: Auth Service**

- Create Spring Boot project in `services/auth-service/`
- Copy from monolith: User entity, AuthService, JwtService, AuthController
- Add NEW endpoint: `GET /api/auth/validate` for token validation
- Run locally on port 8091, test with Postman

**Day 5: Dockerize Auth Service**

- Create `Dockerfile` for Auth Service
- Create `docker-compose.yml` with MySQL + Auth Service
- Both use same `toyStoreDb` database
- Run: `docker-compose up` and test endpoints

**Week 1 End State:**

```
DOCKER
┌────────────────────────────────────────────────┐
│  ┌──────────────┐      ┌──────────────┐       │
│  │    MySQL     │◀─────│ Auth Service │       │
│  │    :3306     │      │    :8091     │       │
│  │  toyStoreDb  │      └──────────────┘       │
│  └──────────────┘                              │
└────────────────────────────────────────────────┘
```

#### Week 2: Service Discovery + API Gateway

| Day | Task | Deliverable |

|-----|------|-------------|

| 6 | Create Eureka Server project | Discovery service running on :8761 |

| 7 | Create API Gateway project | Gateway running on :8080 |

| 8 | Configure Gateway routes | Basic routing working |

| 9 | Add JWT validation filter to Gateway | Security at edge |

| 10 | Test Gateway + Eureka integration | Services discoverable |

#### Week 3-4: Create Product and Order Services

| Day | Task | Deliverable |

|-----|------|-------------|

| 11-12 | Create Product Service (Toy, Category, Brand entities) | Product catalog service |

| 13-14 | Add Feign client to call Auth Service | Inter-service communication |

| 15-16 | Create Order Service (Order, OrderItem entities) | Order management service |

| 17-18 | Add Feign clients to call Auth and Product services | Service mesh forming |

| 19-20 | Integration testing, bug fixes | All services communicating |

**Product Service Structure:**

- Entities: Toy, Category, Brand
- Endpoints: CRUD for products, filter by category/brand
- Feign Client: Calls Auth Service to validate tokens

**Order Service Structure:**

- Entities: Order, OrderItem
- Endpoints: Place order, get orders, update status
- Feign Clients: Auth Service (user info), Product Service (product details)

#### Week 5: Cart Service + End-to-End Testing

| Day | Task | Deliverable |

|-----|------|-------------|

| 21-22 | Create Cart Service with Redis | Shopping cart with caching |

| 23-24 | Add Cart to docker-compose, test Redis integration | Cart working in Docker |

| 25-26 | Update API Gateway routes for all services | Complete routing |

| 27-28 | End-to-end testing: Register -> Login -> Browse -> Cart -> Order | Full user flow |

| 29-30 | Bug fixes, documentation, code cleanup | Tier 1 complete |

**Tier 1 Completion Criteria:**

- [ ] All 4 services running and registered in Eureka
- [ ] API Gateway routing all requests correctly
- [ ] JWT validation working at Gateway level
- [ ] All services connect to shared toyStoreDb
- [ ] Feign clients enable service-to-service calls
- [ ] Cart Service using Redis for session/cache
- [ ] Full user flow working: Register -> Login -> Browse -> Cart -> Order

---

### TIER 2: Important Patterns (Week 6-10)

#### Week 6-7: Apache Kafka Integration

| Day | Task | Deliverable |

|-----|------|-------------|

| 31-32 | Set up Kafka + Zookeeper in Docker | Kafka cluster running |

| 33-34 | Create shared event DTOs | Event contracts defined |

| 35-36 | Order Service publishes OrderCreatedEvent | Producer working |

| 37-38 | Create Inventory Service, consume events | Consumer working |

| 39-40 | Create Notification Service | Multi-topic consumer |

| 41-42 | Implement Dead Letter Queue | Error handling |

**Kafka Topics to Create:**

- `order-events` (OrderCreated, OrderCancelled, OrderCompleted)
- `inventory-events` (StockReserved, StockReleased)
- `payment-events` (PaymentSuccess, PaymentFailed)
- `notification-events` (EmailSent, SmsSent)

#### Week 8: Resilience Patterns

| Day | Task | Deliverable |

|-----|------|-------------|

| 43-44 | Add Resilience4j to all services | Circuit breaker configured |

| 45-46 | Implement fallback methods | Graceful degradation |

| 47-48 | Implement Saga pattern for orders | Distributed transaction |

| 49-50 | Add retry logic with exponential backoff | Resilient communication |

#### Week 9-10: Observability + AWS Basics

| Day | Task | Deliverable |

|-----|------|-------------|

| 51-52 | Set up Zipkin for distributed tracing | Request tracing |

| 53-54 | Set up Prometheus + Grafana | Metrics and dashboards |

| 55-56 | Add custom business metrics | Application insights |

| 57-58 | Create ECR repositories, push images | AWS container registry |

| 59-60 | Deploy to ECS Fargate (basic) | Services running on AWS |

**Tier 2 Completion Criteria:**

- [ ] Kafka handling all async communication
- [ ] Circuit breakers protecting all external calls
- [ ] Saga pattern managing order creation
- [ ] Distributed tracing across all services
- [ ] Basic AWS deployment working

---

### TIER 3: Advanced Features (Week 11-14)

#### Week 11-12: Media Service + S3

| Task | Deliverable |

|------|-------------|

| Create Media Service | New microservice |

| Configure S3 bucket with CORS | Storage ready |

| Implement multipart upload initiation | Large file support |

| Generate presigned URLs | Secure direct uploads |

| Implement upload completion | File assembly |

| Set up CloudFront CDN | Fast media delivery |

| Create thumbnail Lambda | Auto-processing |

#### Week 13-14: Search Service + Advanced Patterns

| Task | Deliverable |

|------|-------------|

| Set up Elasticsearch cluster | Search engine ready |

| Create Search Service | Search microservice |

| Configure Debezium CDC | Real-time sync |

| Implement full-text search API | Search working |

| Implement CQRS in Order Service | Read/write separation |

| Implement Outbox pattern | Reliable messaging |

| Add rate limiting to Gateway | API protection |

**Tier 3 Completion Criteria:**

- [ ] Video/image uploads working via S3
- [ ] Product search via Elasticsearch
- [ ] CDC keeping search index in sync
- [ ] CQRS pattern implemented
- [ ] Rate limiting protecting APIs

---

### TIER 4: Expert Level (Week 15+)

#### Week 15-17: Kubernetes Migration

| Task | Deliverable |

|------|-------------|

| Create Kubernetes manifests for all services | K8s deployment files |

| Set up EKS cluster | Managed Kubernetes |

| Deploy all services to EKS | Services running on K8s |

| Configure Ingress | External access |

| Set up Horizontal Pod Autoscaler | Auto-scaling |

#### Week 18-20: Service Mesh + GitOps

| Task | Deliverable |

|------|-------------|

| Install Istio service mesh | Mesh running |

| Configure mTLS between services | Encrypted communication |

| Implement canary deployments | Progressive delivery |

| Set up ArgoCD | GitOps workflow |

| Create CI/CD pipeline | Automated deployments |

---

## Key Files to Create (Tier 1 Priority)

1. **`infrastructure/docker/docker-compose.base.yml`** - Core services
2. **`infrastructure/service-discovery/`** - Eureka Server
3. **`infrastructure/api-gateway/`** - Spring Cloud Gateway
4. **`services/auth-service/`** - Authentication microservice
5. **`services/product-service/`** - Product catalog microservice
6. **`services/order-service/`** - Order management microservice
7. **`services/cart-service/`** - Shopping cart microservice
8. **`shared/common-dto/`** - Shared data transfer objects

---

## Success Metrics

| Tier | Key Metric |

|------|------------|

| Tier 1 | All services running, discoverable, and communicating |

| Tier 2 | Events flowing through Kafka, resilience patterns active |

| Tier 3 | Media uploads and search working, advanced patterns implemented |

| Tier 4 | Production-ready Kubernetes deployment with GitOps |

---

## Recommended Daily Workflow

1. **Morning (2 hours):** Learn theory/concepts for the day's topic
2. **Afternoon (3-4 hours):** Implement the feature
3. **Evening (1 hour):** Test, document, and commit changes

## Prerequisites Before Starting

- [ ] Docker Desktop installed
- [ ] JDK 17 installed
- [ ] IDE (IntelliJ IDEA recommended)
- [ ] Postman for API testing
- [ ] AWS account (for Tier 2+)
- [ ] Git repository created