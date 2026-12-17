# Student Management API (Spring Boot CRUD)

A REST API to manage students, built with Spring Boot, Spring Data JPA and MySQL.
It supports full CRUD operations, **soft delete** and request validation.

## Tech Stack

- Java 17
- Spring Boot (Web MVC, Data JPA, Validation)
- MySQL
- Maven

## Features

- Create, read, update and delete students
- Soft delete (record is hidden, not removed) and hard delete (record is removed permanently)
- Input validation for name, email, roll number, age and course
- Proper HTTP status codes (201, 200, 400, 404)

## Project Structure

```
src/main/java/org/example/springboot
├── controller   -> REST endpoints
├── service      -> business logic
├── repository   -> database access (JPA)
└── entity       -> Students entity
```

## How to Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/gopalkumar9761/student-crud-springboot.git
   cd student-crud-springboot
   ```
2. **Create the database** in MySQL
   ```sql
   CREATE DATABASE springboot;
   ```
3. **Set environment variables** (the password is not stored in the code)
   ```bash
   # Windows (PowerShell)
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="your_password"

   # Linux / Mac
   export DB_USERNAME=root
   export DB_PASSWORD=your_password
   ```
   Optional: `DB_URL` (default: `jdbc:mysql://localhost:3306/springboot`).
4. **Run the app**
   ```bash
   ./mvnw spring-boot:run
   ```
   The API starts on `http://localhost:8080`.

## API Endpoints

Base URL: `/api/student`

| Method | Endpoint | Description | Success | Error |
|--------|----------|-------------|---------|-------|
| POST   | `/create` | Create a student | 201 | 400 (invalid data) |
| GET    | `/get/{id}` | Get one student | 200 | 404 |
| GET    | `/get/all` | Get all active students | 200 (empty list if none) | - |
| PUT    | `/update/{id}` | Update a student | 200 | 400, 404 |
| PATCH  | `/delete-soft/{id}` | Soft delete a student | 200 | 404 |
| DELETE | `/delete-hard/{id}` | Permanently delete a student | 200 | 404 |

### Example request

`POST /api/student/create`

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "rollNo": 101,
  "age": 20,
  "course": "B.Tech CSE"
}
```

### Example response (201 Created)

```json
{
  "id": 1,
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "rollNo": 101,
  "age": 20,
  "course": "B.Tech CSE",
  "deleted": false
}
```

## Future Improvements

- Global exception handling with custom error messages
- JWT authentication with Spring Security
- Pagination and search
- Swagger / OpenAPI documentation
- Unit and integration tests
- Docker and cloud deployment

## Author

Gopal Kumar - [GitHub](https://github.com/gopalkumar9761)
