# Object-Oriented Student Management System

## A. Project Overview

This project is a Student Management System developed in Java using Object-Oriented Programming (OOP) principles.

The program stores student information, manages courses, calculates GPA statistics, and processes student data using arrays.

The main goals of this project are to practice Java fundamentals, classes and objects, constructors, methods, encapsulation, arrays, and composition.

## B. Class Descriptions

### 1. Student Class

The `Student` class represents an individual student.

**Fields:**
- `name` — student's name.
- `id` — student's identification number.
- `major` — student's field of study.
- `gpa` — student's Grade Point Average.
- `credits` — number of earned credits.

All fields are private to support encapsulation.

**Constructor:**

The constructor accepts the student's name, ID, and major. GPA and credits are initialized to `0.0` and `0`.

**Main methods:**
- Getters and setters for accessing and modifying fields.
- `addCredits(int c)` — adds credits to the student.
- `updateGPA(double newGPA)` — updates the student's GPA.
- `isHonors()` — checks whether the student's GPA is at least 3.5.
- `toString()` — returns the student's information as a string.

### 2. Course Class

The `Course` class represents a course and contains an array of `Student` objects.

**Fields:**
- `courseName` — name of the course.
- `instructor` — course instructor.
- `students` — array containing Student objects.

**Main methods:**
- `addStudent(Student s, int index)` — adds a student to the course.
- `courseAverageGPA()` — calculates the average GPA of students in the course.
- `highestCreditStudent()` — finds the student with the highest number of credits.
- `toString()` — returns information about the course.

The Course class demonstrates composition because it contains an array of Student objects.

### 3. Main Class

The `Main` class contains the program's entry point and demonstrates how the Student and Course classes work together.

It creates five students, updates their GPA and credits, adds them to a course, and displays student and course information.

It also includes three methods for array processing:
- `getTopStudent(Student[] arr)` — finds the student with the highest GPA.
- `countHonors(Student[] arr)` — counts students with honors.
- `totalCredits(Student[] arr)` — calculates the total credits of all students.

## C. How to Compile and Run

Make sure Java JDK is installed.

Open a terminal in the project directory and run:

```bash
javac src/main/java/*.java
java -cp src/main/java Main
```

## D. Program Output

Screenshots of the program output:

![Program output](docs/screenshots/program-output.png)

## E. Reflection

While working on this project, I learned how to create and use classes and objects in Java. I practiced writing constructors, methods, getters, and setters. I also learned how to work with arrays of objects and how to use loops and conditional statements to process student information.

One of the challenges was understanding how different classes interact with each other, especially how the Course class stores Student objects. Encapsulation helped me understand why fields should be private and accessed through methods. Overall, this project helped me understand the basic principles of Object-Oriented Programming and how to organize a Java program into separate classes.
