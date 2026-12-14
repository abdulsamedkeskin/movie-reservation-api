# Movie Reservation API

<a href="https://www.postman.com/solar-capsule-600972/public-workspace/collection/924euxk/movie-reservation-api">Postman Collection URL</a>

A backend REST API for a cinema ticket booking system built with Java 21 and Spring Boot. It handles user authentication, movie catalogs, theater and screen layouts, showtime schedules, and seat reservations.


## What It Does

- **Auth & Roles:** User registration and login with JWT tokens, separating admin actions (managing movies, theaters, schedules) from regular user actions (booking tickets).
- **Cinema Management:** Create and update movies, theaters, screens, and seat configurations.
- **Showtimes & Bookings:** Schedule movies on specific screens, check seat availability, and handle ticket reservations.
- **Error Handling:** Global exception handling for clean, consistent HTTP error responses.

## Project Structure

```text
src/main/java/.../
├── controller/   # REST endpoints
├── service/      # Business logic
├── repository/   # Spring Data JPA interfaces
├── entity/       # Database models
├── dto/          # Request/response payloads
├── security/     # JWT filters and Spring Security config
└── exception/    # Custom exceptions and global handler
