# Student Management System

A console-based Student Management System built with **Core Java**, demonstrating
Object-Oriented Programming, the Collections Framework, and File Handling —
no external libraries or frameworks required.

## Features

- Add, update, delete, and view student records
- Search students by name (partial match)
- Add marks per student and auto-compute average + letter grade
- Sort students by average score (ascending/descending)
- Class-wide summary (total students, class average)
- Persistent storage to a CSV file — data survives between runs

## Tech Stack

- **Core Java** (Java 8+)
- **OOP**: encapsulation (private fields + getters/setters), single-responsibility
  classes, custom checked exceptions
- **Collections Framework**: `LinkedHashMap` for O(1) lookups with predictable
  ordering, `Comparator` for sorting, `List`/`ArrayList` for query results
- **File Handling**: `java.io` (`BufferedReader`/`BufferedWriter`) with
  try-with-resources for CSV persistence

## Project Structure

```
StudentManagementSystem/
├── src/
│   └── com/portfolio/sms/
│       ├── Main.java                  # Console menu / entry point
│       ├── model/
│       │   └── Student.java           # Student entity + CSV (de)serialization
│       ├── service/
│       │   └── StudentService.java    # Business logic (CRUD, search, sort)
│       ├── util/
│       │   └── FileHandler.java       # File I/O for persistence
│       └── exception/
│           ├── StudentNotFoundException.java
│           └── InvalidMarksException.java
├── data/
│   └── students.csv                   # Generated automatically on first save
└── README.md
```

## How to Run

```bash
# From the project root
javac -d bin $(find src -name "*.java")
java -cp bin com.portfolio.sms.Main
```

Data is auto-loaded from `data/students.csv` on startup (if present) and
saved back on exit (option `0`) or manually via option `9`.

## Design Notes

- `Student` exposes an unmodifiable view of its marks list to protect
  encapsulation — callers must go through `addMark()` to mutate state.
- `StudentService` is decoupled from I/O; `FileHandler` is decoupled from
  business logic — each class has one responsibility, making the code easy
  to extend (e.g., swapping CSV for a database later via JDBC).
- Custom checked exceptions (`StudentNotFoundException`,
  `InvalidMarksException`) make error handling explicit and demonstrate
  exception design as part of the public API.

## Possible Extensions

- Swap `FileHandler` for a JDBC-backed repository (natural next step in a
  Core Java → JDBC learning path)
- Add unit tests with JUnit
- Add course/subject-level marks instead of a flat list
- Wrap in a simple Servlet/JSP or Spring Boot REST API



