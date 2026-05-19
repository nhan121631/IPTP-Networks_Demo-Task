# Library Task

A small Spring Boot service managing books and authors.

## Prerequisites

- Java 25
- Maven 3.8+
- Docker (for Postgres)

## Start the database

```bash
docker compose up -d
```

## The Task

The current schema allows each book to have one author. Your task is to extend it so that a book can have multiple 
authors, and an author can appear on multiple books.

Do not re-create the database schema from scratch.
Use liquibase migrations to update the database schema and data.

## AI Usage

You are free to use or don't use AI.
If you use AI, please submit a session transcript with the submission.
Please check how to extract the session transcript *before* you start working on the task.

### Running the tests

```bash
# Baseline — must stay green throughout your work.
mvn test -Dtest=BookRepositoryTest

# Task — make these pass. Remove @Disabled from BookRepositoryTaskTest when you are done.
mvn test -Dtest=BookRepositoryTaskTest
```
