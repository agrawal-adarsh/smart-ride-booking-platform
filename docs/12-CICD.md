# 12 - CI/CD

## Delivery Pipeline
A CI/CD pipeline automates build, test, image creation, and deployment for each service.

## Suggested Stages
- Checkout and dependency restore
- Unit and integration tests
- Static analysis and security checks
- Container build and registry push
- Deploy to staging and production environments

## Tooling
- GitHub Actions, GitLab CI, or Jenkins
- Docker image registry
- Kubernetes deployment automation
- Rollback strategy for failed releases
