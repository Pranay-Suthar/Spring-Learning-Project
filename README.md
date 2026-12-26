# Learner — Journal App API

A Spring Boot learning project implementing a RESTful **Journal Application** backed by **PostgreSQL**, secured with **Spring Security + JWT**, and documented with **Swagger / OpenAPI**.

---

## Tech Stack

- **Java:** 25
- **Framework:** Spring Boot `4.1.1` (WebMVC, Data JPA, Security)
- **Database:** PostgreSQL (`postgresql` JDBC driver)
- **Authentication:** Stateless JWT (`jjwt` `0.13.0`) & BCrypt password hashing
- **API Docs:** SpringDoc OpenAPI / Swagger UI (`2.6.0`)
- **Utilities:** Lombok

---

## Features

- User signup and login returning signed JWT bearer tokens
- Stateless authentication via `JwtFilter` and HTTP Basic support
- Method-level authorization (`@PreAuthorize`) ensuring users can only access/modify their own accounts and journal entries
- Role-based admin endpoints (`ROLE_ADMIN`)
- Full CRUD for user-owned journal entries persisted in PostgreSQL
- Interactive API documentation with Swagger UI

---

## Project Structure

```text
src/main/java/com/ultima/maxima/
├── config/
│   ├── SpringSecurity.java          # Security filter chain, JWT filter, BCrypt encoder
│   └── SwaggerConfig.java           # OpenAPI metadata & tags
├── controller/
│   ├── PublicController.java        # /public/signup, /public/login
│   ├── JournalEntryController.java  # /journal CRUD endpoints
│   ├── UserController.java          # /user profile, password change, delete
│   └── AdminController.java         # /admin user management
├── dto/
│   ├── PasswordChangeRequest.java
│   └── UserUpdateRequest.java
├── entity/
│   ├── User.java
│   └── JournalEntry.java
├── filter/
│   └── JwtFilter.java               # Extracts and validates Bearer JWTs
├── repository/
│   ├── UserRepository.java
│   └── JournalEntryRepository.java
├── service/
│   ├── UserService.java
│   ├── UserDetailsServiceImpl.java
│   └── JournalEntryService.java
├── utilis/
│   └── JwtUtil.java                 # JWT generation & validation
└── LearnerApplication.java
```

---

## Getting Started

### Prerequisites

- **Java 25**
- **PostgreSQL** running locally on port `5432`
- **Maven** (or use the included Maven Wrapper `mvnw` / `mvnw.cmd`)

### 1. Create the PostgreSQL Database

Create a database named `journal_db` in PostgreSQL:

```sql
CREATE DATABASE journal_db;
```

### 2. Configure `application.properties`

Update `src/main/resources/application.properties` with your local PostgreSQL credentials:

```properties
spring.application.name=Learner

spring.datasource.url=jdbc:postgresql://localhost:5432/journal_db
spring.datasource.username=postgres
spring.datasource.password=<your-postgres-password>

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

springdoc.swagger-ui.path=/docs
```

### 3. Run the Application

On **Windows**:
```powershell
.\mvnw.cmd spring-boot:run
```

On **macOS / Linux**:
```bash
./mvnw spring-boot:run
```

The server starts on `http://localhost:8080`.

---

## API Documentation (Swagger UI)

Once the app is running, open Swagger UI at:

```text
http://localhost:8080/docs
```

---

## API Endpoints

For protected endpoints (`/journal/**`, `/user/**`, `/admin/**`), include the token returned by `/public/login` in the `Authorization` header:

```text
Authorization: Bearer <your-jwt-token>
```

### Public (`/public`)

| Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `POST` | `/public/signup` | Register a new user | `{"username": "...", "password": "..."}` |
| `POST` | `/public/login` | Authenticate & get JWT | `{"username": "...", "password": "..."}` |

### Journal Entries (`/journal`) — *Authenticated (owner only)*

| Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `GET` | `/journal/{username}` | Get all journal entries for user | — |
| `POST` | `/journal/{username}` | Create a new journal entry | `{"name": "...", "desc": "..."}` |
| `PUT` | `/journal/{username}/{id}` | Update a journal entry by ID | `{"name": "...", "desc": "..."}` |
| `DELETE` | `/journal/{username}/{id}` | Delete a journal entry by ID | — |

### Users (`/user`) — *Authenticated (owner only)*

| Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `GET` | `/user/{username}` | Get user details | — |
| `PUT` | `/user/{username}` | Update username | `{"username": "..."}` |
| `PUT` | `/user/{username}/password` | Change password | `{"oldPassword": "...", "newPassword": "..."}` |
| `DELETE` | `/user/{username}` | Delete user account | — |

### Admin (`/admin`) — *Requires `ADMIN` role*

| Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `GET` | `/admin/all-users` | List all users | — |
| `POST` | `/admin/create-admin` | Create an admin user | `{"username": "...", "password": "..."}` |
