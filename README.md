# SkillSwap Hub – Backend API

Production-style Spring Boot 3 REST API for the SkillSwap Hub barter-learning platform.

## Prerequisites

- **JDK 17+**
- **Maven 3.9+** (or use your IDE’s Maven integration)
- **MySQL 8+** running locally (or adjust the JDBC URL)

## Database setup

1. Create a database (optional; JDBC URL can use `createDatabaseIfNotExist=true` as in the example):

   ```sql
   CREATE DATABASE skillswap CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. Copy [`src/main/resources/application-dev.example.yml`](src/main/resources/application-dev.example.yml) to `application-dev.yml` (gitignored) and set username, password, and a long random JWT secret.

3. Run with the `dev` profile:

   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=dev
   ```

Or edit [`src/main/resources/application.yml`](src/main/resources/application.yml) defaults (`root`/`root` are placeholders).

## Run

```bash
cd skillswap-backend
mvn spring-boot:run
```

API base URL: `http://localhost:8080`

Swagger UI: `http://localhost:8080/swagger-ui.html`  
OpenAPI JSON: `http://localhost:8080/v3/api-docs`

CORS is enabled for `http://localhost:5173` (Vite dev server).

## Sample requests

### Register

```http
POST /api/auth/register
Content-Type: application/json
```

```json
{
  "name": "Alex Rivers",
  "email": "alex@example.com",
  "password": "password123",
  "location": "Berlin",
  "bio": "Woodworker and mentor."
}
```

**Response (201):** `token`, `tokenType: Bearer`, `user` (no password).

### Login

```http
POST /api/auth/login
Content-Type: application/json
```

```json
{
  "email": "alex@example.com",
  "password": "password123"
}
```

### Authenticated call

```http
GET /api/users/profile
Authorization: Bearer <token>
```

### Add skill to catalog

```http
POST /api/skills/add
Authorization: Bearer <token>
Content-Type: application/json
```

```json
{
  "skillName": "Python",
  "description": "Backend and scripting"
}
```

### Link skill to current user

```http
POST /api/skills/user/add
Authorization: Bearer <token>
Content-Type: application/json
```

```json
{
  "skillId": 1,
  "type": "OFFERED"
}
```

`type` is `OFFERED` or `WANTED`.

### Find reciprocal matches

```http
GET /api/matches/find
Authorization: Bearer <token>
```

### Send swap request

```http
POST /api/requests/send
Authorization: Bearer <token>
Content-Type: application/json
```

```json
{
  "receiverId": 2,
  "offeredSkillId": 1,
  "requestedSkillId": 2,
  "message": "Let’s swap sessions this month."
}
```

### Admin (requires `ADMIN` role)

```http
GET /api/admin/users?page=0&size=20
Authorization: Bearer <admin_jwt>
```

## Security notes

- Set `app.jwt.secret` to a **long random string** (32+ bytes) in production; the default in `application.yml` is for local dev only.
- Passwords are hashed with **BCrypt**.
- JWT is sent in the `Authorization: Bearer` header.

## Project layout

- `com.skillswap.controller` – REST controllers  
- `com.skillswap.service` – business logic  
- `com.skillswap.repository` – Spring Data JPA  
- `com.skillswap.entity` – JPA entities  
- `com.skillswap.dto` – request/response DTOs  
- `com.skillswap.security` – JWT filter, token provider, user details  
- `com.skillswap.config` – Security, CORS, JWT properties  
- `com.skillswap.exception` – global handler and custom exceptions  
- `com.skillswap.util` – DTO mappers  
