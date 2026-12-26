# Employee Management System

## Project Overview
A RESTful Employee Management System developed using Java and Spring Boot. The application allows users to manage employee records with CRUD operations, validation, exception handling, DTOs, pagination, sorting, and search functionality.

## Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Hibernate
- Maven
- Postman
- Eclipse IDE

## Features
- Create employee records
- Retrieve all employees
- Retrieve employee by ID
- Update employee details
- Delete employee records
- Input validation
- Custom exception handling
- DTO-based data transfer
- Pagination and sorting
- Search employees by name
- Search employees by department

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Create employee |
| PUT | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |
| GET | `/employees/page` | Pagination and sorting |
| GET | `/employees/search/name` | Search by name |
| GET | `/employees/search/department` | Search by department |

## Database
PostgreSQL database: `employee_db`

## How to Run
1. Clone the repository.
2. Configure PostgreSQL database credentials in `application.properties`.
3. Run the application using Eclipse or Maven.
4. Access the API at `http://localhost:8082`.

## Developer
Java Developer | Spring Boot | PostgreSQL