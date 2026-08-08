# Employee Management System

A console-based Employee Management System developed using **Java**, **JDBC**, and **PostgreSQL**. The project demonstrates CRUD operations, database connectivity, authentication, object-oriented programming, and SQL queries.

This project was built to strengthen Java backend fundamentals before moving to Servlet/JSP and Spring Boot development.

---

## Features

### User Authentication
- Secure login
- Three login attempts
- Logout functionality

### Department Management
- Add Department
- View Departments
- Update Department
- Delete Department

### Employee Management
- Add Employee
- View Employees
- Update Employee
- Delete Employee
- Search Employee by ID
- Search Employee by Name

### Database Features
- JDBC Connectivity
- PreparedStatement
- ResultSet
- SQL JOIN
- Foreign Key Relationship
- PostgreSQL Database

---

## Technologies Used

- Java 17 (or latest)
- JDBC
- PostgreSQL
- IntelliJ IDEA 
- Git & GitHub

---

## Project Structure

```
EmployeeManagementSystem
│
├── src
│   │
│   ├── database
│   │      DBConnection.java
│   │      UserDatabase.java
│   │      DepartmentDatabase.java
│   │      EmployeeDatabase.java
│   │
│   ├── menu
│   │      MainMenu.java
│   │
│   ├── model
│   │      User.java
│   │      Department.java
│   │      Employee.java
│   │
│   └── Main.java
│
├── sql
│      01_create_database.sql
│      02_create_tables.sql
│      03_insert_sample_data.sql
│
├── README.md
│
└── .gitignore
```

---

## Database Design

### Users

| Column | Type |
|---------|------|
| user_id | SERIAL |
| username | VARCHAR(50) |
| password | VARCHAR(100) |

---

### Departments

| Column | Type |
|---------|------|
| department_id | SERIAL |
| department_name | VARCHAR(100) |
| location | VARCHAR(100) |

---

### Employees

| Column | Type |
|---------|------|
| employee_id | SERIAL |
| first_name | VARCHAR(50) |
| last_name | VARCHAR(50) |
| email | VARCHAR(100) |
| phone | VARCHAR(15) |
| salary | DECIMAL |
| joining_date | DATE |
| department_id | INTEGER (Foreign Key) |

---

## Database Relationship

```
Departments
-------------------------
department_id (PK)
department_name
location
        │
        │ 1
        │
        ▼
Employees
-------------------------
employee_id (PK)
first_name
last_name
email
phone
salary
joining_date
department_id (FK)
```

---

## Concepts Used

### Java
- Object-Oriented Programming
- Classes & Objects
- Constructors
- Getters & Setters
- Packages
- ArrayList
- Loops
- Switch Case
- Exception Handling

### JDBC
- Connection
- PreparedStatement
- ResultSet
- executeQuery()
- executeUpdate()
- try-with-resources

### SQL
- INSERT
- SELECT
- UPDATE
- DELETE
- JOIN
- LIKE
- ORDER BY

---

## Application Flow

```
Main

↓

Login

↓

Main Menu

├── Department Management
│      ├── Add
│      ├── View
│      ├── Update
│      └── Delete
│
├── Employee Management
│      ├── Add
│      ├── View
│      ├── Update
│      ├── Delete
│      └── Search
│
├── Logout
│
└── Exit
```


---

## Sample Screens

### Login

```
Username :

Password :
```

### Main Menu

```
1. Department Management

2. Employee Management

3. Logout

4. Exit
```

### Department Menu

```
Add Department

View Departments

Update Department

Delete Department
```

### Employee Menu

```
Add Employee

View Employees

Update Employee

Delete Employee

Search Employee
```

---

## Future Improvements

- Input Validation
- Reports & Dashboard
- Role-Based Authentication
- Password Encryption
- Logging
- Unit Testing
- Exception Handling
- Export Reports to PDF/Excel

---
