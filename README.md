# Student Management System

## ADP372S Mini Assignment 1

This project demonstrates **Builder Design Pattern**, **Inheritance**, **Polymorphism**, and **SOLID Principles** in Java.

The system manages different types of students:

- Undergraduate Student  
- Graduate Student  

Each student has required and optional attributes, and the **Builder Pattern** is used to construct student objects.

---

## Design Patterns Used

### Builder Pattern
Used to create student objects with flexible attributes without using complex constructors.

**Example:**

```java
UndergraduateStudent student = new UndergraduateStudent.Builder("U123", "Samkelo")
        .email("samkelo@university.ac.za")
        .department("IT")
        .creditHours(5)
        .scholarshipAmount(2000)
        .build();

