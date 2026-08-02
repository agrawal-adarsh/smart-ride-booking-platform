# 16 - Architectural Decisions

## Key Decisions
- Adopt microservices to isolate ride, payment, and notification concerns
- Use PostgreSQL for transactional consistency and Redis for performance
- Use Kafka to decouple asynchronous workflows
- Containerize services with Docker and orchestrate with Kubernetes
- Favor cloud-native deployment on AWS for scalability and reliability

## Trade-offs
- Microservices add operational complexity compared with a monolith
- Event-driven systems require stronger observability and idempotency handling
