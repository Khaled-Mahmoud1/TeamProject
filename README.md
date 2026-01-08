# Employee Management System (Java OOP)

A console-based **Employee Management System** built using **Core Java** and **Object-Oriented Programming (OOP)** principles.  
The project is designed as a **training/team project** to practice clean code, OOP concepts, and basic data management using `ArrayList`.

---

## 📌 Project Overview

This system allows managing different types of employees through a **menu-driven console application**.  
Users can add employees, view all employees, search by ID, delete employees, and calculate payments using a common interface.

The project focuses on **design clarity**, **readability**, and **proper separation of responsibilities**, without using advanced Java topics outside the training scope.

---

## 🎯 Project Objectives

- Practice **Object-Oriented Programming** concepts in Java
- Understand how to use:
    - Abstract classes
    - Interfaces
    - Inheritance
    - Polymorphism
    - Encapsulation
- Build a clean and structured **console application**
- Work with collections using `ArrayList`
- Prepare a **GitHub-ready project** suitable for training and team collaboration

---

## 🧩 System Features

✔ Add different types of employees  
✔ Display all employees with full details  
✔ Search for an employee by ID  
✔ Delete an employee by ID  
✔ Calculate employee payments using an interface  
✔ Prevent duplicate employee IDs  
✔ Menu-driven interactive console system

---

## 👥 Employee Types

The system supports three types of employees:

### 🔹 Full-Time Employee
- Has a base salary
- Receives an additional bonus
- Salary = Base Salary + Bonus

### 🔹 Part-Time Employee
- Paid based on working hours
- Salary = Hours Worked × Hourly Rate

### 🔹 Freelancer
- Paid per project
- Salary = Number of Projects × Rate per Project

Each employee type calculates salary differently using **polymorphism**.

---

## 🧠 OOP Concepts Used

### ✅ Encapsulation
- All attributes are private or protected
- Accessed using getters
- Data is hidden from direct access

### ✅ Inheritance
- All employee types inherit from the abstract `Employee` class

### ✅ Polymorphism
- Each employee type overrides `calculateSalary()`
- The system treats all employees as `Employee` references

### ✅ Abstraction
- `Employee` is an abstract class
- `calculateSalary()` is implemented differently by each subclass

### ✅ Interface
- `Payable` interface defines a common payment contract
- Implemented by `Employee`
- Used in the system to calculate payments without knowing the employee type

---
## Sample Menu :

=== Employee Management System ===
1. Add Full Time Employee
2. Add Part Time Employee
3. Add Freelancer
4. Display All Employees
5. Search Employee by ID
6. Delete Employee by ID
7. Display Payments
8. Exit

---