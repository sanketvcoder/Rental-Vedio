# Rental Video Application

This is a full-stack backend Spring Boot application (REST) for a rental video platform with JWT-based role auth (ADMIN & CUSTOMER), video catalog, and rentals.

## Quick start
1. Update `src/main/resources/application.properties` with your MySQL credentials and a secure `jwt.secret`.
2. Build and run: `mvn clean package` then `java -jar target/rental-video-0.0.1-SNAPSHOT.jar` or `mvn spring-boot:run`.
3. Seeded admin: `admin@rental.com` / `admin123`.

## Endpoints
- `GET /` — welcome
- `POST /api/auth/register` — register user
- `POST /api/auth/login` — login -> returns token
- `GET /api/video/` — list videos
- `POST /api/video/` — create video (ADMIN)
- `POST /api/rentals/{videoId}` — rent video (authenticated)
- `POST /api/rentals/{rentalId}/return` — return rental (authenticated)
