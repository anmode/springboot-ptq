# Spring Boot: JWT‑Secured Library Management API

**Duration:** 45 mins  **Score:** 75

## Overview
Extend the partially‑implemented Spring Boot service to support JWT‑based login and role‑guarded CRUD endpoints for a library. Tokens expire after **1 hour**.

## Roles
* **MEMBER** – view book catalogue, rent/return own books
* **LIBRARIAN** – view + create/update books
* **ADMIN** – full CRUD

## Required Endpoints

| Method | Endpoint | Roles | Description |
|--------|----------|-------|-------------|
| POST | `/api/login` | public | Returns JWT |
| GET | `/api/books` | MEMBER+ | List all books |
| POST | `/api/books` | LIBRARIAN+ | Add a book |
| PUT | `/api/books/{id}` | LIBRARIAN+ | Update book |
| DELETE | `/api/books/{id}` | ADMIN | Delete book |

### Error Payload
```json
{ "message": "Access denied. You do not have the required permissions." }
```

## How to run
```bash
./mvnw spring-boot:run
```

Running tests:
```bash
./mvnw test
```
