## Decision-001

### Topic
Project Structure

### Decision
Maven Multi Module Monorepo

### Why?
- Easy dependency management
- Single repository
- Interview friendly
- Easier CI/CD

### Alternatives Considered
- Polyrepo

### Status
Accepted

## Decision-002

### Topic

Common Library

### Decision

The common-lib module will be a plain Java library (JAR), not a Spring Boot application.

### Reason

- No executable application required.
- Contains only shared code such as BaseEntity, ApiResponse, exceptions, utilities, validation, and constants.
- Lightweight and reusable across all microservices.

## Decision-003

### Topic
BaseEntity

### Decision
Created a shared abstract BaseEntity class inside common-lib.

### Why?

- Avoid code duplication
- Follow DRY principle
- Common audit fields across all entities
- Centralized entity behavior

## Decision-004

Topic

API Response Wrapper

Decision

Created a generic ApiResponse<T>.

Reason

- Consistent API contract
- Compile-time type safety
- Frontend simplicity
- Reusable response model

## Decision-005

### Topic
Error Response Model

### Decision
Created a dedicated ErrorResponse class instead of reusing ApiResponse.

### Reason
- Cleaner separation of success and error responses
- Easier global exception handling
- Consistent error contract

## Decision-006

Topic:
Exception Hierarchy

Decision:
Created custom business exception hierarchy.

Reason:
- Better readability
- Centralized exception handling
- Custom error codes
- Clean service layer

## Decision-007

### Topic
Centralized Constants

### Decision

Created ApiConstants classes.

### Reason

- Avoid hardcoded values
- Improve consistency
- Easier maintenance

## Decision-008

## BaseEntity

All entities inherit from BaseEntity.

### Common Audit Fields

- created_at
- created_by
- updated_at
- updated_by
- deleted
- version

### Why?

- DRY Principle
- Optimistic Locking
- Soft Delete
- Auditing

## Decision-008

### Topic

Service Discovery

### Decision

Use Netflix Eureka as the service registry.

### Reason

- Dynamic service discovery
- No hardcoded URLs
- Load balancing support
- Better scalability

## @SpringBootApplication

Combination of:

- @Configuration
- @EnableAutoConfiguration
- @ComponentScan

Purpose:

Bootstraps the Spring Boot application.

## Discovery Service

Responsibilities:
- Service Registry
- Service Discovery
- Instance Health Tracking
- Registry Management

Port:
8761

## Why Config Server?

Instead of storing configuration in every microservice,
we centralized configuration using Spring Cloud Config Server.

Benefits:

- Single source of truth
- Easier environment management
- No duplicated configuration
- Better maintainability

## API Gateway Technology

Decision:
Spring Cloud Gateway with WebFlux.

Reason:
It provides a reactive, non-blocking API gateway suitable for high-concurrency microservices.

## Gateway Startup Sequence

Configuration is fetched before service registration to ensure externalized configuration is available before bean initialization and Eureka registration.

Decision:
Dynamic routing using Discovery Locator.

Reason:
Avoid hardcoded routes.
Automatically discover newly registered services.