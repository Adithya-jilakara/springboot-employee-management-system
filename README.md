# Employee Management System

A Spring Boot based Employee Management System that performs complete CRUD (Create, Read, Update, Delete) operations using Spring MVC, Thymeleaf, Spring Data JPA, Hibernate, and MySQL.

---

## Project Overview

This project allows users to manage employee records through a web-based interface. Users can add new employees, view employee details, update employee information, and delete employee records. The application follows a layered architecture using Controller, Service, Repository, and Model layers.

---

## Features

- Add New Employee
- View Employee List
- Update Employee Details
- Delete Employee Records
- Dynamic Thymeleaf UI
- MySQL Database Integration
- Spring MVC Architecture
- Hibernate ORM Support
- Spring Data JPA Repository Layer
- Layered Project Structure

---

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate

### Frontend
- Thymeleaf
- HTML

### Database
- MySQL

### Tools
- Maven
- Spring Tool Suite (STS)
- MySQL Workbench
- Git & GitHub

### Libraries
- Lombok

---

## Project Architecture

```text
Browser
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
MySQL Database
```

---

## Project Structure

```text
src/main/java
└── com.vcube.employeemanagementsystem
    ├── controller
    │     └── EmployeeController.java
    │
    ├── model
    │     └── Employee.java
    │
    ├── repository
    │     └── EmployeeRepository.java
    │
    ├── service
    │     └── EmployeeService.java
    │
    ├── serviceimpl
    │     └── EmployeeServiceImpl.java
    │
    └── EmployeeManagementSystemApplication.java

src/main/resources
├── templates
│     └── employee-form.html
│
└── application.properties
```

---

## CRUD Operations

The Employee Management System provides complete CRUD (Create, Read, Update, Delete) functionality. Users can add new employee records through the employee registration form, view all employees in a dynamically generated table, update existing employee information using the edit feature, and remove employee records using the delete functionality. All operations are performed through a user-friendly web interface and are synchronized with the MySQL database using Spring Data JPA and Hibernate.

---

## Screenshots

### Home Page

![Home Page](screenshots/home-page.png)

### Employee Records

![Employee Records](screenshots/employee-records.png)

### Edit Employee

![Edit Employee](screenshots/edit-employee.png)

### MySQL Database

![Database](screenshots/mysql-database.png)

---

## Database Setup

Create a database in MySQL:

```sql
CREATE DATABASE employeedb;
```

Use the database:

```sql
USE employeedb;
```

The employee table will be automatically created by Hibernate when the application starts.

You can also import the provided:

```text
employeedb.sql
```

file.

---

## Application Configuration

Update the database credentials in:

```properties
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.thymeleaf.cache=false

server.port=9999
```

---

## How To Run

1. Clone the repository

```bash
git clone https://github.com/yourusername/employee-management-system.git
```

2. Open the project in Spring Tool Suite or Eclipse

3. Create MySQL database

```sql
CREATE DATABASE employeedb;
```

4. Update database username and password in application.properties

5. Run

```text
EmployeeManagementSystemApplication.java
```

6. Open browser

```text
http://localhost:9999/
```

---

## Concepts Learned

Through this project, I learned:

- Spring Boot Project Setup
- MVC Architecture
- Controller Layer
- Service Layer
- Repository Layer
- Dependency Injection
- Spring Data JPA
- Hibernate ORM
- Entity Mapping
- Thymeleaf Form Binding
- Data Binding
- CRUD Operations
- MySQL Integration
- Git & GitHub Project Management

---

## Future Enhancements

- Form Validation
- Pagination
- Search Functionality
- Sorting
- Exception Handling
- Spring Security Authentication
- Role Based Authorization
- REST APIs
- Responsive UI using Bootstrap

---

## Author

### Adithya Jilakara

Java Full Stack Developer Aspirant

Skills:
- Java
- JDBC
- Servlets
- JSP
- Spring Boot
- Hibernate
- MySQL
- HTML
- CSS
- Bootstrap
- JavaScript
- Git & GitHub

---

