# task-tracker-api

A **Spring Boot** REST API practice project built to solidify core web MVC concepts, HTTP semantics, request/response binding, and clean controller-service separation.

Built as my hands-on **REST API practice application** in Spring Boot after mastering foundational IoC and Dependency Injection, focusing on clear resource modeling, explicit HTTP status codes (`200`, `201`, `204`, `400`, `404`), and thread-safe in-memory state for rapid local testing.

## Key Concepts & Features Practiced

* **RESTful Routing & HTTP Methods:** Implemented CRUD endpoints (`POST`, `GET`, `PUT`, `DELETE`) using `@RestController`, `@RequestMapping("/api/tasks")`, `@GetMapping`, `@PostMapping`, `@PutMapping`, and `@DeleteMapping`.
* **Request Extraction & Payload Binding:** Worked with `@PathVariable` for resource IDs, `@RequestParam(required = false)` for optional status filtering (`?status=DONE`), and `@RequestBody` with Java `record` DTOs (`TaskRequest`, `TaskResponse`).
* **Explicit HTTP Responses (`ResponseEntity`):** Returned accurate status codes and headers, including `201 Created` with `Location` header on task creation, `200 OK` on reads/updates, `204 No Content` on deletion, and `400`/`404` for invalid input or missing resources.
* **Service Layer & Thread-Safe Store:** Encapsulated business logic and status normalization inside `@Service` (`TaskService`) backed by `ConcurrentHashMap` and `AtomicLong`.

## API Endpoints

| Method | Endpoint | Description | Success Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/tasks` | Create a new task from JSON request body | `201 Created` |
| `GET` | `/api/tasks` | List all tasks (optional `?status=` filter) | `200 OK` |
| `GET` | `/api/tasks/{id}` | Fetch a single task by ID | `200 OK` / `404 Not Found` |
| `PUT` | `/api/tasks/{id}` | Update an existing task by ID | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/tasks/{id}` | Delete a task by ID | `204 No Content` / `404 Not Found` |

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── swapnil/
│   │           └── restlab/
│   │               ├── RestLabApplication.java
│   │               └── task/
│   │                   ├── TaskRequest.java
│   │                   ├── TaskResponse.java
│   │                   ├── TaskService.java
│   │                   └── TaskController.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
        └── com/
            └── swapnil/
                └── restlab/
                    └── RestLabApplicationTests.java
```

## How to Run & Test

### Start the Server

```bash
./mvnw spring-boot:run
```

### Sample Requests (`curl`)

Create a task (`201 Created`):

```bash
curl -i -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Finish Spring Boot REST lab","status":"IN_PROGRESS"}'
```

Filter tasks by status (`200 OK`):

```bash
curl -s "http://localhost:8080/api/tasks?status=IN_PROGRESS"
```

Update a task (`200 OK`):

```bash
curl -i -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Finish Spring Boot REST lab","status":"DONE"}'
```

Delete a task (`204 No Content`):

```bash
curl -i -X DELETE http://localhost:8080/api/tasks/1
```

## License
This project is licensed under the [MIT License](LICENCE).
