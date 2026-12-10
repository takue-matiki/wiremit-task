# Wiremit Transfers API

A RESTful money transfer service developed as part of the
Wiremit Graduate Trainee Engineering Take-Home Practical.

## Technology Stack

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL 16
- Maven
- JUnit 5
- Mockito
- Docker
- Docker Compose
- GitHub Actions

## Features

- Customer and recipient management through database records
- Create money transfers
- Automatic 3% transfer fee calculation
- Minimum transfer fee of USD 2.00
- Transfer amount validation (USD 10 - USD 1,000)
- Retrieve transfers by ID
- Cancel pending transfers
- List customer transfers
- Filter transfers by status
- Database health checking
- Automated tests

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /health | Database health check |
| POST | /transfers | Create transfer |
| GET | /transfers/{id} | Get transfer |
| PATCH | /transfers/{id}/cancel | Cancel transfer |
| GET | /customers/{id}/transfers | List customer transfers |

## Prerequisites

- Docker Desktop or Docker Engine
- Docker Compose

Java 17 and Maven are required if running tests
directly on your machine.

## Running the Application

### 1. Clone the repository

    git clone https://github.com/takue-matiki/wiremit-task.git

    cd wiremit-transfers

### 2. Configure environment variables

Copy the example environment file:

    cp .env.example .env

Update the credentials if necessary.

### 3. Start the application

    docker compose up --build -d

The API will be available at:

    http://localhost:8080

### 4. Check application health

    http://localhost:8080/health

## Running Tests

Execute:

    mvn clean verify

## Database

The application uses PostgreSQL.

The database schema and sample data are automatically
loaded when PostgreSQL initialises a new database volume.

SQL scripts are available in the database directory:

- schema.sql
- data.sql
- queries.sql

## CI/CD

GitHub Actions automatically runs Maven verification
and builds the Docker image on pushes and pull requests.

Workflow configuration:

    .github/workflows/ci.yml

## Architecture

The application follows a layered architecture:

- Controller layer
- Service layer
- Repository layer
- Entity layer
- DTO layer
- Exception handling layer

## Design Decisions

- BigDecimal is used for monetary calculations.
- Database constraints enforce data integrity.
- DTOs separate API requests and responses from entities.
- Spring Data JPA handles database operations.
- Docker Compose provides a reproducible environment.
- Environment variables keep configuration separate
  from application code.

## Future Improvements

- Add authentication and authorisation.
- Implement transfer payment processing.
- Add transaction audit logging.
- Introduce pagination for transfer history.
- Add comprehensive database integration tests.
- Add API documentation using OpenAPI/Swagger.
- Introduce structured application monitoring.

## Developer

Takudzwa Matiki

+263 71 306 3232

takuematich@gmail.com

Graduate Trainee Engineering Practical
