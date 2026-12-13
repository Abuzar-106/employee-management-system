# Employee Management System

A RESTful Employee Management System built using **Java, Spring Boot, Spring Data JPA, and MySQL**. This application provides APIs to manage employee records with CRUD operations, search, pagination, sorting, and input validation.

## Features

- Create, retrieve, update, and delete employee records.
- Search employees by first name or last name.
- Filter employees by department.
- Pagination and dynamic sorting.
- Input validation using Jakarta Bean Validation.
- Custom exception handling.
- MySQL database integration using Spring Data JPA.
- Interactive API documentation using Swagger UI.
- Unit testing with JUnit and Mockito.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Spring Boot 4.0.10 | Backend Framework |
| Spring Data JPA | Database Operations |
| MySQL 8 | Relational Database |
| Maven | Build Management |
| JUnit 5 | Unit Testing |
| Mockito | Mock Testing |
| Swagger / OpenAPI | API Documentation |

## Project Structure

```text
employee-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/abuzar/ems/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── OpenApiConfig.java
│   │   │   └── EmployeeManagementSystemApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE employee_management;
```

Configure your database connection in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set your MySQL password as an environment variable.

**Windows PowerShell:**

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

Never commit your actual database password to GitHub.

## Installation and Setup

**1. Clone the repository**

```bash
git clone https://github.com/Abuzar-106/employee-management-system.git
```

**2. Navigate to the project**

```bash
cd employee-management-system
```

**3. Configure the database**

Create the MySQL database and set the `DB_PASSWORD` environment variable.

**4. Run the application**

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

**5. Access the application**

```text
http://localhost:8080
```

## API Endpoints

Base URL: `http://localhost:8080/api/employees`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/department/{department}` | Filter by department |
| GET | `/api/employees/search?name=Abuzar` | Search by name |
| GET | `/api/employees/pagination?page=0&size=5` | Paginated employee list |
| GET | `/api/employees/sort?field=salary&direction=desc` | Sort employees |

## Swagger API Documentation

Interactive API documentation is available through Swagger UI:

http://localhost:8080/swagger-ui/index.html

Use Swagger UI to explore, execute, and test the available REST API endpoints.

## Running Tests

Run the automated test suite:

```powershell
.\mvnw.cmd test
```

The project includes unit tests using JUnit and Mockito.

## Author

**Abuzar Khan**

- GitHub: [Abuzar-106](https://github.com/Abuzar-106)

---

If you find this project useful, feel free to explore the repository and its implementation.