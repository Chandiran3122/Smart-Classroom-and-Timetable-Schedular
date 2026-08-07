# AI-Powered Smart Classroom & Timetable Scheduler - Backend Infrastructure

## Technology Stack
- **Language:** Java 21 LTS
- **Framework:** Spring Boot 3.3.4 / 4.x
- **Build Tool:** Maven
- **Database:** MySQL 8.4 (InnoDB)
- **Migrations:** Flyway
- **Cache:** Redis 7.2
- **Security:** Spring Security 6, JWT (io.jsonwebtoken)
- **Documentation:** OpenAPI 3.0 (Swagger)

## Environment Profiles
- `dev`: Local development profile using MySQL on `localhost:3306` with `root` / `ram@12345`.
- `test`: H2 in-memory test database for automated unit tests.
- `prod`: AWS RDS / Kubernetes production environment.

## Running Locally
```bash
# Run with dev profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## API Documentation
Once running, Swagger UI is available at:
`http://localhost:8080/api/v1/swagger-ui.html`
