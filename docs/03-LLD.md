# 03 - Low-Level Design

## Service Responsibilities
- Auth Service: login, token issuance, and role validation
- Ride Service: create/accept/cancel ride, update status, calculate fare
- Driver Service: availability, location updates, trip assignment
- Payment Service: payment intent creation and transaction confirmation
- Notification Service: send confirmation, reminders, and completion alerts

## Core Data Models
- User: id, name, email, phone, role, status
- Driver: id, userId, vehicleInfo, location, rating
- Ride: id, riderId, driverId, pickup, drop, fare, status
- Payment: id, rideId, amount, currency, paymentStatus
- TripEvent: id, rideId, eventType, timestamp

## Integration Patterns
- Synchronous REST calls for booking operations that require immediate response
- Event-driven messaging for notifications, analytics, and downstream updates
- Idempotency keys for payment and booking retries
