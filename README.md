# Distributed Job Scheduler

## Overview

A Spring Boot based Distributed Job Scheduler that supports secure job execution using JWT authentication, worker management, retry mechanisms, dead-letter queues, execution history, and monitoring.

## Features

- JWT Authentication
- User Registration & Login
- Job Management
- Worker Management
- Automatic Scheduler
- Retry Mechanism
- Dead Letter Queue (DLQ)
- Execution History
- Dashboard APIs
- Swagger/OpenAPI Documentation
- Global Exception Handling
- SLF4J Logging
- PostgreSQL Database

## Technology Stack

- Java 21
- Spring Boot 3.5
- Spring Security
- Spring Data JPA
- PostgreSQL
- JWT
- Swagger OpenAPI
- Maven
- Docker (Optional)

## Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── security
 ├── config
 ├── exception
 └── enums
```

## APIs

### Authentication

- POST /api/auth/register
- POST /api/auth/login

### Jobs

- GET /api/jobs
- POST /api/jobs
- PUT /api/jobs/{id}
- DELETE /api/jobs/{id}

### Workers

- GET /api/workers
- POST /api/workers
- PUT /api/workers/{id}
- DELETE /api/workers/{id}

## Security

JWT Authentication protects all APIs except:

- /api/auth/**
- /swagger-ui/**
- /v3/api-docs/**

## Database

PostgreSQL

## Author

K. Bala Sai Swaroop