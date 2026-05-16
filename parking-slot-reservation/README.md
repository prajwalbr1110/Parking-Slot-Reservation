# Parking Slot Reservation System

A real-time parking slot booking system that prevents double-booking under concurrent requests using **Optimistic Locking** and **Redis caching**.

## Engineering Decisions
- **Optimistic Locking** (`@Version`) instead of pessimistic locking — avoids thread contention and deadlocks under high concurrency
- **Redis** caches booked slot IDs — serves fast availability reads without hitting PostgreSQL on every request
- **Eventual consistency** accepted on reads (Redis may briefly show stale availability), but **strong consistency** enforced at write time via optimistic lock

## Prerequisites
- Java 17+
- Maven 3.8+
- Docker & Docker Compose

## How to Run

### Step 1: Start PostgreSQL and Redis
```bash
docker-compose up -d
```

### Step 2: Run the Application (IntelliJ or Maven)
```bash
mvn spring-boot:run
```
App starts on `http://localhost:8080`

---

## API Endpoints

### Get Available Slots
```
GET /api/parking/slots/available
GET /api/parking/slots/available?slotType=CAR
```

### Book a Slot
```
POST /api/parking/book
Content-Type: application/json

{
  "slotId": 1,
  "vehicleNumber": "TN01AB1234",
  "driverName": "Arjun Kumar"
}
```

### Release a Slot
```
POST /api/parking/release/{reservationId}
```

### Get Reservations by Vehicle
```
GET /api/parking/reservations?vehicleNumber=TN01AB1234
```

---

## How Optimistic Locking Works Here
1. Two users try to book Slot #3 simultaneously
2. Both read the slot (version = 1)
3. First user saves → version becomes 2
4. Second user tries to save → Hibernate detects version mismatch → throws `ObjectOptimisticLockingFailureException`
5. Second user gets a clear error: *"Slot was just booked by another user"*

## Seeded Data
On startup, the app auto-creates:
- 10 CAR slots (CAR-01 to CAR-10)
- 5 BIKE slots (BIKE-01 to BIKE-05)
- 3 TRUCK slots (TRUCK-01 to TRUCK-03)
