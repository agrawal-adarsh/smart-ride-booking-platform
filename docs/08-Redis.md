# 08 - Redis

## Role in the System
Redis is used for low-latency caching, rate limiting, session storage, and temporary ride state.

## Common Use Cases
- Cache driver availability and route metadata
- Store short-lived booking tokens
- Maintain rate-limit counters
- Support leaderboards or hotspot reads

## Operational Notes
- Configure memory limits and eviction policies
- Use TTLs for temporary data
- Separate logical caches by service domain
