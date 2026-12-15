# Student Management System

## A. Project Overview

This project is a Student Management System developed using Java for Assignment 1 of the Object-Oriented Programming course.

The Student class manages student information, including names, IDs, majors, GPAs, and earned credits. The Course class manages course information, such as course name, its instructor's name and its students. The program allows students to be added to courses and performs calculations such as average GPA, highest GPA, total credits, and the number of honors students.

The project demonstrates fundamental Java and Object-Oriented Programming concepts, including classes, objects, constructors, encapsulation, methods, arrays, loops, and conditional statements.

## B. Class Descriptions

### Student.java

The Student class represents an individual student.

**Private fields:**
- `name` – student's full name.
- `id` – student's identification number, consisting of a default S and 3 numbers.
- `major` – student's academic program.
- `gpa` – student's grade point average.
- `credits` – total earned credits from courses.

**Constructor:**

The constructor accepts the student's name, ID, and major. GPA and credits are initialized to 0.0 and 0.

**Methods:**
- Getters and setters to access and modify private fields.
- `addCredits(int c)` – adds the student's earned credits.
- `updateGPA(double newGPA)` – updates the student's GPA.
- `isHonors()` – checks whether the GPA is at least 3.5.
- `toString()` – returns the student's information as text.

### Course.java

The Course class represents an academic course.

**Private fields:**
- `courseName` – name of the course.
- `instructor` – name of the instructor.
- `students[]` – array containing Student objects.

The Course class demonstrates composition by storing and managing multiple Student objects.

**Methods:**
- `addStudent(Student s, int index)` – adds a student to a specific array position.
- `courseAverageGPA()` – calculates the average GPA of students in the course.
- `highestCreditStudent()` – finds the student with the highest number of earned credits.
- `toString()` – returns a summary of the course.

### Main.java

The Main class contains the driver program.

It creates five Student objects, updates their GPAs and credits, stores them in an array, and prints their information.

It also implements three static methods:

- `getTopStudent(Student[] arr)` – finds the top student with the highest GPA.
- `countHonors(Student[] arr)` – counts honors students with a GPA of at least 3.5.
- `totalCredits(Student[] arr)` – calculates the total earned credits.

Finally, the program creates a Course object, adds all five students, and displays course statistics.

## C. Program Results

The program was successfully compiled and executed using javac *.java and java Main commands.

The test scenario produced the following results:

| Calculation | Result |
|---|---:|
| Top student | Murat Muratov |
| Number of honors students | 3 |
| Total earned credits | 265 |
| Course average GPA | 3.48 |
| Highest-credit student | Murat Muratov |

## D. Screenshots

The screenshot of program output in cmd is uploaded in docs>screenshots folder.
![Program output](docs/screenshots/program-output.png)

## E. Reflection Section

During this assignment, I learned how to organize a Java program using multiple classes and objects. I practiced creating constructors, defining private fields, implementing getters and setters, and working with arrays of objects. I also learned how to create and work with repositories, how to organize README.md and how to run java files using cmd. One challenge i faced was running java files since i didnt have the necessary programs in my computer. Luckily I resolved it with the help of AI and the internet. I admit that AI assisted me writing some parts of the java code, but since it was all basic, I wrote almost all of it myself.
I learned encapsulation along the way. By keeping fields private and accessing them through methods, the program has better control over its data and it also reduces redundancy. I also learned how classes can work together through composition, as demonstrated by the Course class managing an array of Student objects. Overall, this assignment helped me better understand the structure and practical application of Object-Oriented Programming in Java.
