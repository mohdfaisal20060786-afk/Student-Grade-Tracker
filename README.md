# Student Grade Tracker

### Java-Based Student Management Application

## 1. Project Overview

Student Grade Tracker is a Java Swing-based desktop application designed to manage student records and analyze their academic performance.

The application allows users to add, view, search, update, and delete student records. It also calculates average, highest, and lowest marks and generates a summary report.

## 2. Project Objectives

- To manage student academic records.
- To calculate student grades automatically.
- To analyze academic performance.
- To practice Java Object-Oriented Programming.
- To implement Java Collections and GUI concepts.

## 3. Features

- Add Student
- View All Students
- Search Student by Name
- Update Student Details
- Delete Student
- Automatic Grade Calculation
- Average Marks Calculation
- Highest and Lowest Score
- Topper Identification
- Summary Report
- Input Validation

## 4. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming |
| Java Swing | Graphical User Interface |
| Java AWT | GUI components |
| ArrayList | Store student records |
| VS Code | Development environment |

## 5. Project Structure

```text
StudentGradeTracker/
│
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── GradeTracker.java
│   └── StudentGradeTrackerGUI.java
│
├── screenshots/
├── README.md
└── .gitignore
```

## 6. Grade Criteria

| Marks | Grade |
|---|---|
| 90–100 | A+ |
| 80–89.99 | A |
| 70–79.99 | B |
| 60–69.99 | C |
| 50–59.99 | D |
| 40–49.99 | E |
| Below 40 | F |

## 7. How to Run the Project

**Requirements:** Java JDK and VS Code.

1. Open the project folder in VS Code.
2. Open the integrated terminal.
3. Compile the Java files:

```bash
javac -d . src/*.java
```

4. Run the application:

```bash
java src.Main
```

## 8. Concepts Implemented

- Classes and Objects
- Encapsulation
- ArrayList
- Methods
- Loops and Conditional Statements
- Event Handling
- Exception Handling
- Java Swing Components

## 9. Data Storage

Student records are stored in an ArrayList during application execution. The records are temporary and are cleared when the application is closed.

## 10. Conclusion

The Student Grade Tracker project demonstrates the practical implementation of Java programming concepts through a graphical student management application. It provides a simple way to manage student records and analyze academic performance.