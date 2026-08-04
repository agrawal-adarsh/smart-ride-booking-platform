# 15 - Interview Preparation

# What is the difference between <dependencies> and <dependencyManagement>?

- dependencies actually adds the dependency to the current module's classpath. dependencyManagement only centralizes dependency versions and configuration. Child modules must still declare the dependency if they want to use it, but they can omit the version because it is inherited from the parent.

# Why Generic API Response class ApiResponse<T>? Why didn't you use Object?

- A generic response wrapper allows us to return different payload types while maintaining a consistent API response structure. It provides compile-time type safety, avoids unnecessary casting, and improves code reusability. Using Object removes type safety and requires casting. Generics allow the compiler to validate the response type at compile time, reducing runtime errors.

# Why separate ErrorResponse?

- To keep success and error responses independent and simplify global exception handling.

# Why custom exceptions?

- To provide meaningful business errors, centralized handling, custom error codes, and better maintainability.ui

# Why extend RuntimeException?

- Business exceptions represent programming or business rule violations that generally should not be forced into checked exception handling. Using RuntimeException keeps service-layer code cleaner while allowing centralized handling through @ControllerAdvice.

# Why use a constants class instead of hardcoded strings?

- To avoid duplication, maintain consistency, reduce typos, and simplify maintenance.

# Why private constructor for constants? Why final

- Because the class only contains static constants and should never be instantiated,  and final because no one can inherit.

# Why didn't you keep all error codes inside common-lib?

- We intentionally kept only truly shared constants in the common library. Business-specific error codes belong to their respective bounded contexts because each microservice should evolve independently. This avoids unnecessary coupling and prevents unrelated services from requiring dependency updates whenever a single service introduces a new business error.

# Why spring-data-jpa but not spring-boot-starter-data-jpa?

- common-lib executable Spring Boot application nahi hai. Hume Tomcat, Hibernate auto-config, DataSource nahi chahiye. Hume sirf annotations aur Spring Data infrastructure chahiye.


# @MappedSuperclass vs @Entity?

- Applied on a parent class.
- No table is created for the parent.
- Child @Entity inherits all mapped fields.

# @Version

- @Version enables optimistic locking.
- Hibernate includes the current version in the UPDATE statement.
- If another transaction has already modified the row, the version won't match and Hibernate throws OptimisticLockException.
- This prevents lost updates without locking the row.

# @EntityListeners

- listen auditing events 
Insert -> createdAt -> Update -> updatedAt

# Spring Data JPA dependency hai phir bhi jakarta.persistence-api alag kyu add ki?

- spring-data-jpa Spring Data abstraction provide karta hai (Repositories, Auditing, etc.). jakarta.persistence-api JPA specification ke annotations (@Entity, @Column, @Version, @MappedSuperclass) provide karta hai. Hum annotation classes directly use kar rahe hain, isliye dependency classpath me available honi chahiye.

# Why do we need Eureka?

Without Eureka:
- Services communicate using hardcoded host and port.
- Any port or instance change requires configuration updates.

With Eureka:
- Services register themselves with the registry.
- Other services discover them using the service name.

# What is BOM?

- A Bill of Materials (BOM) is a special Maven POM that centralizes dependency versions. By importing the BOM in dependencyManagement, child modules can declare Spring Boot and Spring Cloud dependencies without specifying versions, ensuring compatibility across the project.

## Why use Spring Boot BOM?

- Centralized dependency version management.
- Child modules don't specify versions.
- Prevents incompatible dependency combinations.

## What is a BOM?

- Bill Of Materials.
- Imported inside dependencyManagement.
- Provides compatible versions for a family of libraries.

# Difference between <dependencies> and <dependencyManagement>?

- <dependencies>: Adds libraries to the module's classpath.
- <dependencyManagement>: Centralizes versions and configuration. Child modules must still declare the dependency in <dependencies> to actually use it.

# Why pluginManagement?

- 

# What is @SpringBootApplication?

- @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan

1. @Configuration - Ye class ko configuration class banata hai. Equivalent to XML configuration. Yahi bean definitions hold kar sakti hai.

2. @ComponentScan - Ye package scan karta hai. Example

com.smartride.discovery ke niche jitne bhi

@Component
@Service
@Repository
@Controller

milenge IOC Container bean bana dega.

3. @EnableAutoConfiguration - Ye Spring Boot ka magic hai. Classpath check karta hai. Example

Classpath me 
spring-web - Tomcat configure.
spring-data-jpa - Hibernate configure.
redis - Redis Auto Config

# SpringApplication.run()

- main() -> SpringApplication.run() -> ApplicationContext create -> Environment load -> application.yml read -> Auto Configuration -> Component Scan -> Beans create -> Embedded Server start -> Application Ready

# Maven me dependencyManagement aur pluginManagement me kya difference hai?

1. dependencyManagement
    - Dependency version manage karta hai.
    - Child ko dependency declare karni padti hai.
2. pluginManagement
    - Plugin version/configuration manage karta hai.
    - Child ko plugin declare karna padta hai.

# Why are you using <release> instead of <source> and <target>?

- Since JDK 9, the recommended approach is to use <release> because it configures the language level, generated bytecode version, and the corresponding JDK API together. It avoids inconsistencies that can occur with separate source and target settings.

# Spring Boot Startup Lifecycle

1. JVM starts
2. main()
3. SpringApplication.run()
4. Create SpringApplication object
5. Detect Application Type
   (Servlet / Reactive / None)
6. Prepare Environment
   - Read application.yml
   - Read application.properties
   - Read environment variables
   - Read command-line args
7. Create ApplicationContext
   (AnnotationConfigServletWebServerApplicationContext)
8. Apply Initializers
9. Apply Listeners
10. @ComponentScan starts
11. Bean Definitions registered
12. @Configuration classes processed
13. @EnableAutoConfiguration
14. Auto Configuration classes loaded
15. @Bean methods executed
16. IOC Container creates singleton beans
17. Dependency Injection
18. BeanPostProcessor Before Initialization
19. @PostConstruct
20. afterPropertiesSet()
21. Custom init-method
22. BeanPostProcessor After Initialization
23. Embedded Tomcat starts
24. Application Ready
=============
Application Running
=============
25. Shutdown
26. @PreDestroy
27. destroy()
28. Tomcat Shutdown
29. JVM Exit

# Bean Definition ek metadata hota hai.

- Class
- Scope
- Lazy
- DependsOn
- Init Method
- Destroy Method

# Auto Configuration

- @EnableAutoConfiguration
- META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports
- Loads 100+ AutoConfiguration classes
- Conditions check
- @Bean methods execute
- Beans create

# What happens internally when SpringApplication.run() is called?

- Spring Boot first prepares the environment by loading configuration sources. It then creates the appropriate ApplicationContext based on the application type, performs component scanning to register bean definitions, processes configuration classes and auto-configurations, creates and initializes singleton beans with dependency injection, starts the embedded web server (for servlet applications), publishes lifecycle events, and finally marks the application as ready to accept requests.

# How does Spring identify a @Service class?

- During component scanning, Spring recursively scans the configured base packages. Using Java Reflection, it checks each class for annotations that are themselves annotated with @Component (meta-annotations). Classes marked with @Component, @Service, @Repository, or @Controller are registered as BeanDefinitions in the ApplicationContext and later instantiated as Spring beans.

# Component scanning startup ko slow nahi banata?

- Yes, component scanning and reflection have a startup cost. Spring minimizes it by scanning only the configured base package, reading class metadata without fully loading classes, applying conditional auto-configuration, and supporting features like lazy initialization and AOT processing in Spring Boot 3+, which significantly reduce startup overhead.

# Why Eureka?

- Removes hardcoded host and port.
- Supports dynamic service discovery.
- Enables client-side load balancing.
- Handles multiple service instances.

# How does Eureka detect that a service is down?

- Eureka does not actively ping every service. Instead, each client periodically sends a heartbeat (lease renewal) to the Eureka server, typically every 30 seconds. If the server does not receive heartbeats within the lease expiration duration (default 90 seconds), it marks the instance as expired and removes it from the registry.

# Why is Self Preservation needed?

- Self Preservation protects the registry during temporary network failures. If a large number of heartbeat renewals are suddenly missed, Eureka assumes there may be a network partition rather than actual service failures. Instead of immediately removing instances, it temporarily keeps them in the registry to avoid cascading failures.

# Is Self Preservation always good?

No.
1. Advantage
   - Protects against false service removals during network issues.
   - Keeps the registry stable.
2. Disadvantage
   - A genuinely dead service may remain in the registry for some time.
   - Clients might occasionally receive a stale instance until the registry recovers.
So it's a trade-off between availability and accuracy.

# If one instance of USER-SERVICE crashes, will Eureka remove the entire USER-SERVICE?

- No. Eureka maintains service instances, not just service names. If one instance stops sending heartbeats beyond the lease expiration duration, only that specific instance is removed from the registry. Other healthy instances continue to serve requests.

# Does Eureka perform load balancing?

- No. Eureka is only a Service Registry. It returns the available instances. The client-side load balancer (Spring Cloud LoadBalancer) selects one of those instances based on its load-balancing algorithm.

# Config Server configuration kaha store karta hai?

- Config Server is only a configuration provider. By default it reads configuration from a Git repository and exposes it over HTTP to Config Clients.

# Config Server aur Discovery Server me difference?

| Discovery Server           | Config Server                      |
| -------------------------- | ---------------------------------- |
| Stores service instances   | Stores configuration               |
| Eureka                     | Spring Cloud Config                |
| Used for service discovery | Used for centralized configuration |
| Returns host/port          | Returns properties/YAML            |

# Why is Config Server contacted before beans are created?

- Because Spring needs the external configuration before creating beans. Bean properties, @Value, @ConfigurationProperties, datasource configuration, Kafka configuration, Redis configuration, and many auto-configurations depend on the Environment being fully prepared before the ApplicationContext finishes initialization.

# Why doesn't Config Client read Git directly?

- Because Config Server acts as a centralized configuration provider. Clients remain independent of the underlying storage. Today the backend may be Git; tomorrow it could be Vault, JDBC, S3, or another repository without changing the clients.

# Internal @EnableConfigServer?

- @EnableConfigServer -> Import Config Server Configuration -> Registers REST Controllers -> Registers EnvironmentRepository -> Registers PropertySource beans -> Exposes HTTP Endpoints

# Example - Suppose User Service request bhejti hai. GET /user-service/default

- HTTP Request -> EnvironmentController -> EnvironmentRepository -> GitEnvironmentRepository -> Read user-service.yml -> Merge application.yml -> Return JSON

## Config Server

Purpose:
Provides centralized configuration to all microservices.

Default Backend:
Git Repository

Clients never communicate directly with Git.
They always communicate with Config Server.

# What happens if you enable Config Server without configuring a backend repository?

- Config Server starts creating its EnvironmentRepository during startup. By default it expects a Git backend. If no repository URI is configured, the ApplicationContext fails to start because the Config Server cannot provide configuration to clients.

# Why does Config Server return JSON instead of the YAML file?

- Spring Cloud Config converts configuration from the backend (Git, Vault, etc.) into a standard Environment representation. Clients consume this structured response, making the backend implementation transparent.

# Why API Gateway instead of exposing every microservice directly?

- API Gateway provides a single entry point for clients. It centralizes cross-cutting concerns such as authentication, authorization, routing, rate limiting, logging, monitoring, CORS, and load balancing, allowing business services to focus only on business logic.

# Why does Spring Cloud Gateway use WebFlux instead of Spring MVC?

- Spring Cloud Gateway is built on Project Reactor and Spring WebFlux. It uses a non-blocking, event-driven architecture, allowing it to handle a large number of concurrent requests efficiently with fewer threads.

## Why Spring Cloud Gateway uses WebFlux?

- Non-blocking I/O
- Reactive Programming
- High concurrency
- Lower thread consumption
- Built on Netty instead of Tomcat

# Why does API Gateway use Netty instead of Tomcat?

- Spring Cloud Gateway is built on Spring WebFlux, which uses Reactor Netty as the default embedded server. Netty provides a non-blocking, event-driven architecture suitable for handling a large number of concurrent requests efficiently.

## Gateway Startup Flow

1. Fetch configuration from Config Server
2. Prepare Environment
3. Create ApplicationContext
4. Initialize Beans
5. Register with Eureka
6. Start Netty Server

# Gateway request kaise bhejta hai?

- Route = Request -> Predicate -> Filter -> URI
example: 
routes:
  - id: user-service
    uri: lb://USER-SERVICE
    predicates:
      - Path=/api/users/**
/api/users/**-> Match -> USER-SERVICE -> LoadBalancer -> One Instance -> HTTP Call

# uri: lb://USER-SERVICE

- lb (Load Balancer)
- lb://USER-SERVICE -> Discovery Client -> Eureka -> USER-SERVICE Instances -> Spring Cloud LoadBalancer -> Choose One -> HTTP Request

# Difference http://localhost:8081 vs lb://USER-SERVICE

| Hardcoded URL         | lb://               |
| --------------------- | ------------------- |
| Static                | Dynamic             |
| Instance fixed        | Eureka lookup       |
| No Load Balancing     | Load Balanced       |
| Breaks on port change | Works automatically |

# Why Discovery Locator?

- Discovery Locator automatically creates routes for all services registered in Eureka, reducing manual route configuration and enabling dynamic service discovery.

## lb://

lb stands for Load Balancer.
Gateway asks Eureka for all instances.
Spring Cloud LoadBalancer selects one instance.
Gateway forwards request.

# Why these microservices?

- Each microservice owns a single business capability following the Single Responsibility Principle and Domain-Driven Design (DDD). This allows services to be independently developed, deployed, scaled, and maintained without affecting other services.

# JWT validate sirf Gateway kare ya har service?

- API Gateway performs the primary JWT validation before routing the request.
- Business services perform authorization checks based on user roles and business rules. For highly sensitive operations, services may also validate JWT claims to provide defense in depth.

# Config Server pehle start kyu hota hai?

- Because every microservice depends on externalized configuration during startup.
- Without the Config Server, services cannot load application properties such as database configuration, Eureka server URL, Kafka brokers, Redis configuration, and security settings. Therefore, the Config Server must be available before business services start.

# Eureka pehle ya Config Server?

1. Config Server
2. Discovery Server
3. Business Services
4. API Gateway

- Business services ko pehle configuration chahiye.
- Uske baad hi Eureka me register kar sakte hain.
- Gateway sabse last me aata hai taaki uske paas saare registered services available hon.

# Ride complete hone ke baad Notification Service ko kaise inform karoge?

- Ride Service -> Publish RideCompletedEvent -> Apache Kafka -> Notification Service -> Email, SMS, Push Notification

# Payment Service ko REST se call karoge ya Kafka se?

- Payment authorization (user is waiting) → REST API
- Payment success notification / receipt generation → Kafka Event

# Why Redis instead of storing everything directly in PostgreSQL?

- Because PostgreSQL is optimized for persistent storage, whereas Redis is an in-memory data store optimized for extremely fast read operations.
- Frequently accessed data is served from Redis, reducing database load and improving application response time.

# Cache Hit aur Cache Miss kya hota hai?

- Cache Hit -> Data available in Redis -> Return immediately
------------------------
- Cache Miss -> Query PostgreSQL -> Store in Redis -> Return Response

# REST aur Kafka ek saath kyu use kiya?

- REST -> Immediate response -> User is waiting
------------------------
- Kafka -> Background processing -> User is NOT waiting
Example:
- REST
   - Book Ride
   - Make Payment
   - Get Ride Details
- Kafka
   - Send Notification
   - Generate Analytics
   - Update Dashboard
   - Loyalty Points
   - Audit Logging

# RideCompletedEvent ke multiple consumers ho sakte hain?

Ride Service

↓

RideCompletedEvent

↓

Kafka Topic

↙           ↓            ↘

Payment     Notification     Analytics
Service      Service          Service

Ek hi event ko multiple services consume kar sakti hain bina Ride Service ko unke baare me kuch pata hue. Yehi event-driven architecture ka sabse bada advantage hai.

# Gateway business logic kyu nahi rakhta?

- Because the API Gateway is an infrastructure component, not a business component.
- Its responsibility is to handle cross-cutting concerns such as routing, authentication, service discovery, and request filtering.
- Business logic should remain inside the respective microservices to maintain separation of concerns.

# Gateway ko service ka IP kaise pata chalta hai?

- Client -> API Gateway -> Discovery Server (Eureka) -> Healthy Service Instance -> Spring Cloud LoadBalancer -> Target Microservice

Gateway kabhi hardcoded URL use nahi karta; woh Eureka se available instances leta hai aur LoadBalancer ek healthy instance choose karta hai.

# Actuator aur Prometheus me difference kya hai?

- Spring Boot Actuator -> Exposes metrics
-----------------------
- Prometheus -> Collects & stores metrics
-----------------------
- Grafana -> Visualizes metrics

# Micrometer ka role kya hai?

- Application -> Micrometer -> Converts application metrics -> Prometheus compatible format -> Prometheus

# ELK Stack ka flow explain karo.

- Microservice -> Generate Logs -> Logstash -> Elasticsearch -> Kibana Dashboard

# Logs local file me hi kyu nahi rakhte?

- Because in a distributed microservices architecture there may be multiple instances of each service running across different servers or Kubernetes pods.
- Keeping logs locally makes troubleshooting difficult.
- Centralized logging aggregates logs from all instances into a single searchable platform, enabling efficient debugging and production monitoring.

# Booking Service se Ride Service call fail ho gaya. Kya hoga?

- Booking Service -> Ride Service -> Timeout -> Retry -> Still Failed -> Circuit Breaker Opens -> Fallback Response / Error Response -> Client

# Kafka producer event bhej diya aur Notification Service down hai?

- Ride Service -> Kafka Topic -> Notification Service Down -> Event remains in Kafka -> Notification Service Restarts -> Consumes Pending Event

# Authentication aur Authorization me difference?

- Authentication -> Who are you? -> JWT Generated
----------------------------
- Authorization -> What are you allowed to do? -> Role Verification

# JWT ko Gateway validate kare ya Service?

- Client -> Gateway -> JWT Validation -> Business Service -> Role Validation -> Business Logic

# Developer code push karta hai uske baad kya hota hai?

- Developer -> Feature Branch -> Commit -> Push -> Pull Request -> Code Review -> Merge to Develop -> GitHub Actions -> Build -> Unit Tests -> SonarQube -> Docker Build -> Container Registry -> Kubernetes Deployment -> Production

# CI aur CD me difference?

- CI -> Build, Test, Quality Check
------------------------
- CD -> Deploy -> Kubernetes -> Production

# Agar company kahe ki 10x traffic aa gaya to architecture me kya change karoge?

Current Platform -> Horizontal Scaling -> Kubernetes HPA -> Redis Optimization -> Kafka Partition Scaling -> Database Read Replicas -> Multi-Region Deployment

# Future me architecture ko aur mature kaise banaoge?

- Service Mesh (Istio)
- Distributed Tracing (OpenTelemetry + Jaeger)
- Multi-Region Deployment
- Blue-Green Deployment
- Canary Releases
- Secret Management
- Auto Scaling
- API Versioning

