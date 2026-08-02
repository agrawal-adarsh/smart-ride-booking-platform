# 05 - Database

## Data Storage Strategy
PostgreSQL is the primary transactional store for core business entities, while Redis supports caching and temporary state.

## Suggested Tables
- users
- drivers
- rides
- payments
- ratings
- trip_events

## Design Notes
- Use UUIDs as primary keys for distributed-friendly identity
- Index frequently queried fields such as location, status, and timestamps
- Add soft delete support for auditability
