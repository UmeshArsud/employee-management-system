# Employee Management System (Java + MySQL)

A console-based Employee Management System built using **Core Java** and **MySQL** following industry-standard layered architecture.

This application allows users to manage employee records with full CRUD operations in a clean, user-friendly console interface.

---

## Features

- Add Employee
- View All Employees (Table Format)
- Update Employee Details
- Delete Employee
- Exception Handling (Application never crashes on invalid input)
- Clean Architecture (Service, Repository, Model layers)
- SQL Injection Safe (PreparedStatement)
- Professional Console UI

---

## Project Structure

com.company.ems
│
├── config → Database connection
├── model → Employee entity
├── repository → Database operations
├── service → Business logic
├── exception → Custom exceptions
└── app → Main application


---

## Database Setup

### Create Database

```sql
CREATE DATABASE employee_db;
USE employee_db;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100),
    salary DOUBLE
);