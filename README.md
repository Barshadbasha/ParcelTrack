# ParcelTrack

A shipment lifecycle tracking service built with Spring Boot. Admins book parcels, delivery agents move them through controlled statuses, and anyone with a tracking number can check where a parcel is.

## Features

- Book a parcel and receive a unique tracking number
- Enforced status flow, so a parcel cannot skip steps (for example `BOOKED` straight to `DELIVERED`)
- Full, timestamped status history for every parcel
- Role-based access with Spring Security: admin, agent and public
- Public tracking endpoint that hides the receiver's name and address
- Optimistic locking (`@Version`) so two simultaneous updates cannot silently overwrite each other
- Input validation and clear HTTP status codes (400, 401, 403, 404, 409)
- Unit tests for the status rules and the shipment behaviour

## Status flow

```
BOOKED -> PICKED_UP -> IN_TRANSIT -> OUT_FOR_DELIVERY -> DELIVERED
                                          |   ^
                                          v   |
                                         FAILED
```

A failed delivery can be retried. `DELIVERED` is final.

## Tech stack

- Java 21
- Spring Boot 4.2 (Web, Data JPA, Security, Validation)
- PostgreSQL 16, run with Docker Compose
- Hibernate / JPA
- JUnit 5
- Lombok
- Maven

## API

| Method | URL | Who can call it | Body |
| --- | --- | --- | --- |
| POST | `/api/shipments` | Admin | `{"receiverName":"Anu","address":"Kochi"}` |
| PATCH | `/api/shipments/{trackingNumber}/status` | Admin, agent | `{"status":"PICKED_UP"}` |
| GET | `/api/track/{trackingNumber}` | Anyone | none |

Protected endpoints use HTTP Basic authentication.

### Example responses

| Situation | Status code |
| --- | --- |
| Parcel booked | 201 |
| No login on a protected URL | 401 |
| Logged in with the wrong role | 403 |
| Unknown tracking number | 404 |
| Invalid status change | 409 |
| Blank or missing field | 400 |

## Project structure

```
src/main/java/com/basha/parceltrack
  Status.java               allowed statuses and transitions
  StatusEvent.java          one entry in a parcel's history
  Shipment.java             the parcel entity
  ShipmentRepository.java   data access
  ShipmentService.java      business logic
  ShipmentController.java   REST endpoints
  SecurityConfig.java       roles and access rules
src/test/java/com/basha/parceltrack
  StatusTest.java
  ShipmentTest.java
```

## Run it locally

You need JDK 21, Maven and Docker.

1. Clone the repository.

2. Create a file named `.env` in the project root:

   ```
   DB_PASSWORD=choose-a-password
   ```

3. Create a file named `secrets.properties` in the project root:

   ```properties
   DB_PASSWORD=choose-a-password
   app.admin-password=choose-an-admin-password
   app.agent-password=choose-an-agent-password
   ```

   Both files are listed in `.gitignore`. Use the same `DB_PASSWORD` in both. PostgreSQL sets its password the first time the container starts, so if you change it later, run `docker compose down -v` first (this deletes the local data).

4. Start the database:

   ```
   docker compose up -d
   ```

5. Start the application:

   ```
   mvn spring-boot:run
   ```

   The API is then available at `http://localhost:8080`.

## Run the tests

```
mvn "-Dtest=StatusTest,ShipmentTest" test
```

These unit tests need no database.

## Planned improvements

- JWT authentication with users stored in the database
- Pagination and search
- Database migrations with Flyway
- API documentation with Swagger
- A React front end
- Notifications and caching

## Author
Barshad Basha
[LinkedIn](https://linkedin.com/in/barshadbasha) · [GitHub](https://github.com/barshadbasha)
