# Enrollment System — Backend

A Spring Boot REST API for managing students, courses, and course enrollments — built as a personal project to practice backend fundamentals (layered architecture, business logic validation, JPA relationships) beyond following a tutorial.

## Tech stack

- Java + Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
## Features

- **Students** — CRUD for student records (name, email, group)
- **Courses** — CRUD for courses (title, instructor, credits, capacity)
- **Enrollments** — create, drop, and complete (with grade) enrollments linking a student to a course
- Filtered enrollment lookups by student or by course
- Real business-rule validation, enforced server-side:
    - **Capacity check** — a course can't accept more active enrollments than its `maxCapacity`
    - **Conflict check** — a student can't hold two active enrollments in the same course at once
    - Status transitions are guarded (e.g. a dropped or completed enrollment can't be dropped again)
## Architecture

Each entity follows the same three-layer pattern:

```
Controller  → handles HTTP requests/responses
Service     → business logic and validation
Repository  → database access (Spring Data JPA)
```

Domain data is exposed via Java records (`Student`, `Course`, `Enrollment`), kept separate from the JPA `*Entity` classes used for persistence.

## Running locally

1. Create a PostgreSQL database and update `src/main/resources/application.properties` with your connection details.
2. Run the app:
```bash
   ./mvnw spring-boot:run
```
3. The API is served at `http://localhost:8081`.
## Main endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/student` | List all students |
| GET | `/course` | List all courses |
| GET | `/enrollment?studentId=&courseId=` | List enrollments, optionally filtered |
| POST | `/enrollment` | Create an enrollment (validates capacity + conflict) |
| POST | `/enrollment/{id}/complete` | Mark an enrollment COMPLETED with a grade |
| DELETE | `/enrollment/{id}` | Drop an enrollment |

## Frontend

Paired with a separate React + TypeScript frontend: [enrollment-system-frontend](../enrollment-system-frontend)

## Status

Core functionality complete and working end-to-end with the frontend. Planned next: separate human-facing identifiers (student number, course code) from internal database IDs.
 