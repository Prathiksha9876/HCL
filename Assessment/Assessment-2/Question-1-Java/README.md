Question 1 – Student Performance Analytics and Management System

1. Project Overview

The Student Performance Analytics and Management System is a Java-based application developed to manage student information and analyze academic performance.

The application stores student details, calculates total and average marks, identifies high-performing students, finds the topper, groups students by department, and generates department-wise performance reports.

This project demonstrates Java 17 features, including Lambda Expressions, Functional Interfaces, Stream API, Optional, Immutable Collections, and CompletableFuture.

2. Technologies Used

- Java 17
- Apache Maven
- Visual Studio Code
- Java Stream API
- Functional Interfaces
- Lambda Expressions
- Git and GitHub

3. Project Structure

```text
Question-1-Java/
│
├── pom.xml
├── README.md
│
├── output/
│   └── output.txt
│
└── src/
    └── main/
        └── java/
            └── com/
                └── hcl/
                    ├── Student.java
                    ├── StudentService.java
                    └── Main.java
```

4. Application Features

1. **Student Record Management**
   - Stores student ID, name, department, semester, and marks in three subjects.
   - Maintains at least 10 student records.

2. **Display All Students**
   - Displays complete student information.

3. **Filter High-Scoring Students**
   - Uses Predicate and Stream API to identify students scoring above 75%.

4. **Calculate Average Performance**
   - Uses `mapToDouble()`, `average()`, and `orElse()` to calculate the average percentage.

5. **Identify Topper**
   - Uses Comparator and Optional to find the student with the highest total marks.

6. **Sort Students by Marks**
   - Uses Comparator and Stream API to arrange students in descending order of total marks.

7. **Group Students by Department**
   - Uses `Collectors.groupingBy()` to group students according to their departments.

8. **Department-Wise Performance Report**
   - Uses `DoubleSummaryStatistics` to calculate the number of students, average, highest, and lowest percentages for each department.

9. **Optional for Student Search**
   - Uses Optional to handle cases where a student ID is not found.

10. **Immutable Collections**
    - Uses `List.copyOf()` to return an unmodifiable copy of the student list.

11. **Asynchronous Report Generation**
    - Uses `CompletableFuture.runAsync()` to generate the department performance report asynchronously.

5. Java Concepts Demonstrated

| Concept | Usage |
|---|---|
| Classes and Objects | Student record management |
| Constructor | Initialize student details |
| Encapsulation | Private fields and getter methods |
| ArrayList | Store student records |
| Predicate | Filter students above 75% |
| Lambda Expressions | Define functional operations |
| Method References | Display student details |
| Stream API | Process student records |
| mapToDouble() | Extract percentage values |
| Comparator | Find topper and sort students |
| Optional | Handle missing student records |
| Collectors.groupingBy() | Group students by department |
| DoubleSummaryStatistics | Generate department statistics |
| List.copyOf() | Create an unmodifiable list |
| CompletableFuture | Generate reports asynchronously |

6. How to Run the Project

### Prerequisites

- Install JDK 17 or later.
- Install Apache Maven.
- Open the project in Visual Studio Code.

### Step 1: Open the project folder

Open the `Question-1-Java` folder in VS Code.

### Step 2: Open the terminal

Navigate to the project directory:

```bash
cd Assessment/Assessment-2/Question-1-Java
```

### Step 3: Compile the project

```bash
mvn clean compile
```

### Step 4: Run the application

```bash
java -cp target/classes com.hcl.Main
```

7. Expected Output

The application displays:

- All student records.
- Students scoring above 75%.
- Average student percentage.
- Topper details.
- Students ranked by total marks.
- Students grouped by department.
- Department-wise performance statistics.
- Student search result using Optional.
- Asynchronous report generation status.

Refer to `output/output.txt` for the captured application output.

8. Conclusion

This project demonstrates how Java 17 features can be used to develop a student performance management application. It provides practical experience with object-oriented programming, functional programming, Stream API, collections, exception-safe handling using Optional, and asynchronous processing using CompletableFuture.

The application helps organize student records and analyze academic performance efficiently.
