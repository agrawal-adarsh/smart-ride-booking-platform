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