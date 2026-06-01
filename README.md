# Employee Management System

## Project Overview

Employee Management System is a Spring Boot web application developed using Spring MVC, Thymeleaf, Spring Data JPA, Hibernate, and MySQL. The application allows users to manage employee records through a user-friendly web interface. It supports complete CRUD operations along with advanced features such as validation, pagination, search, sorting, exception handling, and responsive Bootstrap UI.

The project follows a layered architecture consisting of Controller, Service, Repository, and Model layers, making the application maintainable and scalable.

---

## Features

* Add New Employee
* View Employee List
* Update Employee Details
* Delete Employee Records
* Employee Form Validation
* Search Employees by Name
* Sort Employees by Name, Department, and Salary
* Pagination Support
* Global Exception Handling
* Custom Error Page
* Responsive Bootstrap UI
* Confirmation Dialog Before Delete
* Dynamic Thymeleaf Integration
* MySQL Database Integration

---

## Technologies Used

### Backend

* Java
* Spring Boot
* Spring MVC
* Spring Data JPA
* Hibernate

### Frontend

* Thymeleaf
* HTML
* Bootstrap 5

### Database

* MySQL

### Tools

* Maven
* Spring Tool Suite (STS)
* MySQL Workbench
* Git & GitHub

### Libraries

* Lombok
* Jakarta Validation API

---

## Project Architecture

Browser
↓
Controller
↓
Service
↓
Repository
↓
MySQL Database

---

## Project Structure

src/main/java

com.vcube.ems

├── controller

│ └── EmployeeController.java

├── model

│ └── Employee.java

├── repository

│ └── EmployeeRepository.java

├── service

│ └── EmployeeService.java

├── serviceimpl

│ └── EmployeeServiceImpl.java

├── exception

│ ├── EmployeeNotFoundException.java

│ └── GlobalExceptionHandler.java

└── EmployeeManagementSystemApplication.java

src/main/resources

├── templates

│ ├── employee-form.html

│ └── error.html

└── application.properties

---

## CRUD Operations

The Employee Management System provides complete CRUD (Create, Read, Update, Delete) functionality. Users can add employee records using the Bootstrap form, view employee data in a tabular format, update employee information through the edit functionality, and delete records with confirmation prompts. All operations are synchronized with the MySQL database using Spring Data JPA and Hibernate.

---

## Advanced Features Implemented

* Form Validation using Jakarta Validation API
* Pagination using Spring Data Pageable
* Search Employees by Name
* Sorting by Name, Department, and Salary
* Global Exception Handling
* Custom Error Page
* Bootstrap Responsive User Interface
* Dynamic Add/Edit Form
* Delete Confirmation Dialog

---

## Screenshots

### 1. Home Page Dashboard

![Home Page](screenshots/home-page-dashboard.png)

### 2. Add Employee Form

![Add Employee](screenshots/add-employee-form.png)

### 3. Form Validation

![Validation](screenshots/form-validation.png)

### 4. Edit Employee

![Edit Employee](screenshots/edit-employee.png)

### 5. Search Functionality

![Search](screenshots/search-employee.png)

### 6. Sorting Functionality

![Sorting](screenshots/sorting-employees.png)

### 7. Pagination

![Pagination](screenshots/pagination.png)

### 8. Delete Confirmation

![Delete Confirmation](screenshots/delete-confirmation.png)

### 9. Custom Error Page

![Error Page](screenshots/custom-error-page.png)

### 10. MySQL Database Records

![Database](screenshots/mysql-database.png)

---

## Database Setup

Create database:

CREATE DATABASE employeedb;

Use database:

USE employeedb;

The employee table will be created automatically by Hibernate.

You can also import:

employeedb.sql

---

## Application Configuration

Update database credentials in:

src/main/resources/application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/employeedb

spring.datasource.username=root

spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true

spring.jpa.properties.hibernate.format_sql=true

spring.thymeleaf.cache=false

server.port=9999

---

## How To Run

1. Clone the repository

git clone https://github.com/Adithya-jilakara/springboot-employee-management-system.git

2. Open the project in STS or Eclipse

3. Create MySQL database

CREATE DATABASE employeedb;

4. Update database credentials

5. Run:

EmployeeManagementSystemApplication.java

6. Open browser:

http://localhost:9999/

---

## Concepts Learned

Through this project, I learned:

* Spring Boot Project Setup
* MVC Architecture
* Controller Layer
* Service Layer
* Repository Layer
* Dependency Injection
* Spring Data JPA
* Hibernate ORM
* Entity Mapping
* Thymeleaf Form Binding
* Data Binding
* CRUD Operations
* Bean Validation
* Pagination using Pageable
* Search using Derived Query Methods
* Sorting using Spring Data JPA
* Global Exception Handling
* Bootstrap Integration
* MySQL Integration
* Git & GitHub Project Management

---

## Future Enhancements

* Spring Security Authentication
* Role-Based Authorization
* REST API Development
* Angular Frontend Integration
* Dashboard Analytics
* Export Employee Data to Excel/PDF
* Docker Deployment

---

## Author

Adithya Jilakara

Java Full Stack Developer Aspirant


