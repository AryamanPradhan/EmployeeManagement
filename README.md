# Employee Management REST API

A backend REST API to create, read, update and delete (CRUD) employee records.
Built with **Spring Boot** and **PostgreSQL**.
---

## Tech Stack

| Tool | Version | Used for |
| --- | --- | --- |
| Java (JDK) | 17 | Programming language |
| Spring Boot | 4.2.0 | Backend framework |
| Maven | (bundled) | Dependencies and build |
| PostgreSQL | 19 | Database |
| Hibernate | 7.4 | Maps Java objects to database tables (ORM) |
| IntelliJ IDEA | 2026.3 | Code editor |
| pgAdmin | - | Manage the database visually |
| Postman | - | Test the API |

---

## Dependencies

Added from [Spring Initializr](https://start.spring.io):

| Dependency | Why |
| --- | --- |
| Spring Web | Build REST APIs and run the web server (Tomcat) |
| Spring Data JPA | Talk to the database without writing SQL |
| PostgreSQL Driver | Connect Java to PostgreSQL |
| Validation | Check incoming data (e.g. email format, required fields) |

---

## Project Structure

```
src/main/java/com/ime/employeemanagement
├── EmployeemanagementApplication.java   -> Starts the app
├── entity
│   └── Employee.java                    -> Maps to the "employees" table
├── repository
│   └── EmployeeRepository.java          -> Database operations
├── dto
│   └── EmployeeDTO.java                 -> Shape of request/response JSON + validation
└── exception
    ├── ResourceNotFoundException.java   -> Employee not found (404)
    └── DuplicateResourceException.java  -> Email or code already used (409)

src/main/resources
└── application.properties               -> Database connection settings
```

---

## How the Layers Work

A request travels through the app like this:

```
Postman  ->  Controller  ->  Service  ->  Repository  ->  Database
             (request)      (logic)      (SQL work)      (PostgreSQL)
```

| Layer | Job | Status |
| --- | --- | --- |
| Entity | Java class that represents a table row | Done |
| Repository | Saves, finds and deletes data | Done |
| DTO | Defines the JSON the API accepts and returns | Done |
| Exceptions | Custom errors for "not found" and "duplicate" | Done |
| Service | Business rules (e.g. no duplicate emails) | Next |
| Controller | Receives HTTP requests and sends responses | To do |
| Exception Handler | Turns errors into clean JSON responses | To do |

---

## Database

**Database name:** `employee_db`
**Table name:** `employees`

| Column | Type | Rules |
| --- | --- | --- |
| id | BIGSERIAL | Primary key, auto-generated |
| employee_code | VARCHAR(255) | Required, unique |
| first_name | VARCHAR(255) | Required |
| last_name | VARCHAR(255) | Required |
| email | VARCHAR(255) | Required, unique |
| phone | VARCHAR(255) | Optional |
| department | VARCHAR(255) | Optional |
| designation | VARCHAR(255) | Optional |
| salary | NUMERIC(12,2) | Optional, exact decimal |
| joining_date | DATE | Optional |
| status | VARCHAR(255) | Optional (e.g. ACTIVE) |

**Why these types?**
- `id` is `BIGSERIAL` so PostgreSQL creates it automatically. It matches `Long` in Java.
- `phone` is text, not a number, so leading zeros and `+91` are kept.
- `salary` is `NUMERIC` so money has no rounding errors. It matches `BigDecimal` in Java.

---

## Setup Guide

### 1. Install
- JDK 17
- IntelliJ IDEA
- PostgreSQL (includes pgAdmin)
- Postman

### 2. Create the database
In pgAdmin, open the Query Tool and run:

```sql
CREATE DATABASE employee_db;
```

Then select `employee_db`, open a **new** Query Tool, and run:

```sql
CREATE TABLE employees (
    id            BIGSERIAL PRIMARY KEY,
    employee_code VARCHAR(255) NOT NULL UNIQUE,
    first_name    VARCHAR(255) NOT NULL,
    last_name     VARCHAR(255) NOT NULL,
    email         VARCHAR(255) NOT NULL UNIQUE,
    phone         VARCHAR(255),
    department    VARCHAR(255),
    designation   VARCHAR(255),
    salary        NUMERIC(12,2),
    joining_date  DATE,
    status        VARCHAR(255)
);
```

### 3. Configure the connection
Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
```

- `validate` means Hibernate checks the Java entity matches the table, but does not change the table.
- **Never push your real password to GitHub.**

### 4. Run
Open `EmployeemanagementApplication.java` and click the green Run button.

Success looks like:

```
HikariPool-1 - Start completed.
Started EmployeemanagementApplication in ... seconds
```

## Planned API Endpoints

| Action | Method | URL |
| --- | --- | --- |
| Create employee | POST | `/api/employees` |
| Get all employees | GET | `/api/employees` |
| Get one employee | GET | `/api/employees/{id}` |
| Update employee | PUT | `/api/employees/{id}` |
| Delete employee | DELETE | `/api/employees/{id}` |

---
