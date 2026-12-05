# Day 18 – IDE and Debugging

## Project Details

- **Project:** Student Management System
- **IDE:** Visual Studio Code
- **Language:** Java
- **JDK:** Java 17
- **Build Tool:** Maven

## Practical Tasks Completed

1. Opened the Maven project in VS Code.
2. Compiled and executed the Java application.
3. Set breakpoints.
4. Used Step Over (F10).
5. Used Step Into (F11).
6. Inspected the Gson `fromJson()` method.
7. Inspected local variables in the Debug panel.
8. Expanded and inspected the `Student` object.
9. Added the Watch Expression `student.name`.
10. Used the Debug Console to inspect student values.

## Program Output

See [output.txt](output.txt) for the application output.

## Concepts Learned

- IDE
- Breakpoints
- Step Over (F10)
- Step Into (F11)
- Variables
- Object Inspection
- Watch Expressions
- Debug Console

## How to Run

Compile the project:

```bash
mvn clean compile
```

Run the application:

```bash
mvn exec:java "-Dexec.mainClass=com.hcl.App"
```

## Result

Successfully executed the Student Management application and practised Java debugging using VS Code.
