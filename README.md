# Employee CRUD Application - Spring Boot

## Overview
This is a **Spring Boot RESTful API** project to manage employees.  
It provides full **CRUD (Create, Read, Update, Delete)** operations and uses **Hibernate/JPA** for database interaction with validation and exception handling.

---

## Features
- **Create Employee**  
  Add a single employee or multiple employees at once.
- **Read Employee**  
  Retrieve single employee by ID or get all employees.
- **Update Employee**  
  Update single or multiple employee records.
- **Delete Employee**  
  Delete an employee by ID.
- **Validation**  
  Ensures proper input for employee fields like name, email, and salary.
- **Exception Handling**  
  Custom and global exceptions handle errors like invalid input or employee not found.

---

## Tech Stack
- **Java 17**
- **Spring Boot**
- **Spring Data JPA / Hibernate**
- **PostgreSQL / H2 Database**
- **Maven**
- **REST APIs**
- **VSCode**

---

## Project Structure
src/main/java/com/example/employee/
├── controller/ # REST APIs
├── entity/ # Employee entity with validation
├── repository/ # JPA repository interface
├── service/ # Service layer for business logic
├── exception/ # Custom and global exception handling
└── EmployeeCrudApplication.java # Main Spring Boot application


---

## API Endpoints

| HTTP Method | Endpoint                | Description                   |
|------------|------------------------|-------------------------------|
| POST       | /employees/single       | Add a single employee         |
| POST       | /employees/all          | Add multiple employees        |
| GET        | /employees/{id}         | Get employee by ID            |
| GET        | /employees              | Get all employees             |
| PUT        | /employees/{id}         | Update single employee        |
| PUT        | /employees/all          | Update multiple employees     |
| DELETE     | /employees/{id}         | Delete employee by ID         |

---

## Validation Rules
- `name` - Must not be empty
- `email` - Must be a valid email format
- `salary` - Must be >= 1000

Invalid inputs will return **HTTP 400 Bad Request** with proper error messages.


