# Spring Boot Swagger / OpenAPI Task
Requirements: Java 17 or newer and Maven 3.6.3+.

Run from the project directory:

```sh
mvn clean test
mvn spring-boot:run
```

Open http://localhost:8080/swagger-ui.html (interactive UI) or http://localhost:8080/v3/api-docs (OpenAPI JSON).

The project uses Spring Boot 3 and its compatible springdoc-openapi-starter-webmvc-ui dependency, an OpenAPI configuration bean, @Operation and @Parameter annotations.

## Verify endpoints in Swagger UI
Expand each operation, click Try it out, enter parameters and Execute.
- GET /api/books: 200, list books
- POST /api/books: 201, create using {"title":"Clean Code","author":"Robert Martin"}; note returned ID
- GET /api/books/{id}: 200, retrieve returned ID
- PUT /api/books/{id}: 200, update using the same JSON format
- DELETE /api/books/{id}: 204, delete returned ID
- GET deleted ID: 404

Storage is in memory and resets on restart. No database configuration is required. The supplied tests check that all five operations appear in the OpenAPI document and that listing works.
