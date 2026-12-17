# Day 28 — Sample API Output

These are representative responses from a fresh application run. Generated IDs can differ.

## Create a book
Request: POST /api/books
```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Programming",
  "publishedYear": 2008
}
```
Response: **201 Created**
Header: `Location: http://localhost:8080/api/books/1`
```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Programming",
  "publishedYear": 2008
}
```

## Get all books
Request: GET /api/books
Response: **200 OK**
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "category": "Programming",
    "publishedYear": 2008
  }
]
```

## Search
Request: GET /api/books/search?author=Robert
Response: **200 OK** — returns matching books.

## Get by ID
Request: GET /api/books/1
Response: **200 OK** — returns the matching book.

## Update
Request: PUT /api/books/1
Response: **200 OK** — returns the updated book.

## Delete
Request: DELETE /api/books/1
Response: **204 No Content** — response body is empty.

## Missing ID
Request: GET /api/books/999
Response: **404 Not Found**
