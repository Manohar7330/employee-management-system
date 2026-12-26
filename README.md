# Employee Management System

A RESTful Employee Management System developed using Java, Spring Boot, Spring Data JPA, and PostgreSQL.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- REST APIs
- Eclipse IDE
- Postman

## Features
- Create, retrieve, update, and delete employee records.
- Search employees by name and department.
- Pagination and sorting.
- Input validation.
- Global exception handling.
- DTO-based data transfer.
- PostgreSQL database integration.

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Create employee |
| PUT | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |
| GET | `/employees/search/name?name=Kumar` | Search by name |
| GET | `/employees/search/department?department=IT` | Search by department |
| GET | `/employees/page?page=0&size=5&sortBy=id` | Pagination and sorting |

## Database Configuration

This project uses PostgreSQL.

Configure the following environment variables before running the application:

- `DB_USERNAME`
- `DB_PASSWORD`

Database URL: `jdbc:postgresql://localhost:5432/employee_db`

## How to Run

1. Clone this repository.
2. Open the project in Eclipse or another Java IDE.
3. Configure PostgreSQL and the environment variables.
4. Run `EmployeeManagementApplication.java`.
5. Test the REST APIs using Postman.

## GitHub Repository

[Employee Management System](https://github.com/Manohar7330/employee-management-system)