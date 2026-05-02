# Library Management System (BITS Assignment)

A Spring Boot application that manages **Books** and **Authors** with full Create / Read / Update operations, JSP views, and an in-memory H2 database.

## Stack
- Java 17, Maven
- Spring Boot 3.2 (Web, Data JPA, Validation)
- JSP + JSTL views
- H2 in-memory database
- JUnit 5 + Mockito for tests

## Entity Relationship
**Author 1 — N Book** (One-to-Many). A book belongs to exactly one author; an author can have many books.

## Running

```bash
mvn spring-boot:run
```

Then open: http://localhost:8080/

- Authors page: http://localhost:8080/authors
- Books page (with INNER JOIN view): http://localhost:8080/books
- H2 console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:librarydb`)

The database is auto-populated with 10 authors and 10 books on startup via `data.sql`.

## Tests

```bash
mvn test
```

Covers repository (`@DataJpaTest`) and service (Mockito) layers.

## Project layout

```
src/main/java/com/bits/library/
  entity/          Author, Book (JPA entities)
  dto/             BookAuthorView (join projection)
  repository/      Spring Data JPA repositories + custom @Query
  service/         Business logic, transactional, integrity-violation handling
  controller/      MVC controllers (Home, Author, Book)
  exception/       GlobalExceptionHandler
src/main/resources/
  application.properties, data.sql, static/css/style.css
src/main/webapp/WEB-INF/views/
  home.jsp, error.jsp, authors/*, books/*
src/test/java/com/bits/library/
  repository/BookRepositoryTest
  service/AuthorServiceTest, BookServiceTest
```
