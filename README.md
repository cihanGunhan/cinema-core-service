# Cinema Core Service

Microservice for managing films, theaters, seats and showtimes.

Fetches live movie data from TMDB API. Part of the CinemaTrack microservices architecture.

## Requirements

- Java 21
- Docker Desktop

## Running the Application

Start the database:

```bash
docker run --name cinema-core-db \
  -e POSTGRES_PASSWORD=cinemacore123 \
  -e POSTGRES_DB=cinemacoredb \
  -e POSTGRES_USER=cinemacoreuser \
  -p 5434:5432 -d postgres:15
```

Run the application:

```bash
./mvnw spring-boot:run
```

API runs on `http://localhost:8081`

## API Documentation

Swagger UI available at `http://localhost:8081/swagger-ui/index.html`

## Architecture

Part of a microservices system:

- **cinema-core-service** (this service) — films, theaters, showtimes
- **cinema-booking-service** — reservations, tickets, payments
- **api-gateway** — routes requests to services

Communicates with `cinema-booking-service` via Apache Kafka. Listens for `bilet-satildi` events to mark seats as unavailable.

## Tech Stack

- Java 21 (Temurin LTS)
- Spring Boot 3.5
- Spring Data JPA
- PostgreSQL 15
- Apache Kafka
- TMDB API
- Docker
- Swagger / OpenAPI 3