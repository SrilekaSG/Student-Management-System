# Student Management REST API

A Spring Boot REST API for managing student records, built with an in-memory data store and a clean layered architecture (Controller → Service → Repository).

## Tech Stack

- Java 17
- Spring Boot 4.0.8
- Maven
- Postman (for testing)

## Concepts Demonstrated

- Layered architecture separating concerns across Controller, Service, and Repository layers
- Constructor-based Dependency Injection (no field-level `@Autowired`)
- Spring stereotype annotations: `@RestController`, `@Service`, `@Repository`
- Global exception handling using `@ControllerAdvice` and `@ExceptionHandler`
- Custom unchecked exception (`StudentNotFoundException`) for clean 404 responses

## Project Structure

```
src/main/java/com/student/studentapi/
├── StudentapiApplication.java
├── model/
│   └── Student.java
├── repository/
│   └── StudentRepository.java
├── service/
│   └── StudentService.java
├── controller/
│   └── StudentController.java
└── exception/
    ├── StudentNotFoundException.java
    └── GlobalExceptionHandler.java
```

## Endpoints

| Method | Endpoint          | Description                  |
|--------|-------------------|-------------------------------|
| GET    | `/students`       | Get all students              |
| GET    | `/students/{id}`  | Get a student by ID           |
| POST   | `/students`       | Create a new student          |
| PUT    | `/students/{id}`  | Update an existing student    |
| DELETE | `/students/{id}`  | Delete a student               |

### Sample Request Body (POST / PUT)

```json
{
  "id": 1,
  "name": "Sri",
  "email": "sri@example.com",
  "course": "ECE"
}
```

### Error Response Example

Requesting a non-existent student (e.g. `GET /students/99`) returns:

```json
{
  "timestamp": "2026-07-16T12:00:00.000Z",
  "status": 404,
  "error": "Not Found",
  "path": "/students/99"
}
```

## How to Run

1. Clone the repository:
   ```
   git clone https://github.com/SrilekaSG/student-management-api.git
   ```
2. Import as a Maven project in Eclipse (or any IDE with Maven support)
3. Run `StudentapiApplication.java` as a Java Application
4. The app starts on `http://localhost:8081`
5. Test endpoints using Postman or any REST client

## Notes

- Data is stored in-memory (`HashMap`) and resets on application restart — no database is used in this version.
- Future improvements: persist data using Spring Data JPA + PostgreSQL, add input validation with `@Valid`, add pagination/sorting, add unit tests with JUnit + Mockito.
