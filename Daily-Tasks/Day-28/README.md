# Day 28 — Books REST API

## Objective
Build a REST API to manage books using in-memory storage. The API supports CRUD operations, searching with query parameters, correct HTTP response codes, and Postman testing.

## Features
- Create a book: POST /api/books returns 201 Created and a Location header.
- List books: GET /api/books.
- Get one book: GET /api/books/{id}.
- Update a book: PUT /api/books/{id}.
- Delete a book: DELETE /api/books/{id} returns 204 No Content.
- Search: GET /api/books/search?title=...&author=...&category=... (all filters optional).
- Thread-safe ConcurrentHashMap storage; data resets when the app restarts.

## Structure
- code/books-api: standalone Spring Boot Maven application
- output/API-OUTPUT.md: sample requests and responses
- output/Books-API.postman_collection.json: importable Postman collection

## Run
Requirements: Java 17+ and Maven. From code/books-api:
```bash
mvn spring-boot:run
```
Base URL: http://localhost:8080

## Postman
Import output/Books-API.postman_collection.json. Run Create Book first; its test stores the returned ID in the collection variable. Then run Get All, Get By ID, Search, Update, and Delete. The collection checks 201 + Location on create and 204 + empty body on delete.

## Example create request
```http
POST http://localhost:8080/api/books
Content-Type: application/json

{"title":"Clean Code","author":"Robert C. Martin","category":"Programming","publishedYear":2008}
```

## Example search
```http
GET http://localhost:8080/api/books/search?author=Robert
```

## Notes
- This is a learning exercise; it does not use MySQL or JPA.
- Search is case-insensitive and supports partial matches.
- Missing IDs return 404 Not Found.
- The Location header points to the newly created resource.
- In-memory data is cleared when the application stops.
