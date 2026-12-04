# Assignment 4 — Maven, IDE, and Debugging

## Student Details

- **Student Name:** ____________________
- **Student ID:** ____________________
- **Training / Batch:** HCL
- **Assignment:** 04 — Maven, IDE, and Debugging

## Problem Statement

Create a Java project using Maven and its standard directory structure. Add an external dependency, execute Maven build phases, debug a program containing a logical defect, and analyse a Java stack trace.

## 1. Create a Maven Java Project

This assignment uses the standard Maven layout:

```text
MavenDebuggingProject/
├── pom.xml
└── src/
    ├── main/
    │   └── java/
    │       └── com/hcl/assignment4/
    │           ├── Main.java
    │           ├── OrderCalculator.java
    │           └── StackTraceDemo.java
    └── test/
        └── java/
            └── com/hcl/assignment4/
                └── OrderCalculatorTest.java
```

- `pom.xml` stores project configuration, dependencies, and build settings.
- `src/main/java` contains application source code.
- `src/test/java` contains automated test code.
- Maven compiles application code and tests into the `target` directory.

### Steps in VS Code

1. Install a JDK (Java 17 or later) and Apache Maven.
2. Open the `MavenDebuggingProject` folder in VS Code.
3. Install the **Extension Pack for Java** if it is not already installed.
4. Open the integrated terminal in the folder containing `pom.xml`.
5. Check the tools with `java -version` and `mvn -version`.

## 2. Add an External Dependency

The project uses **JUnit Jupiter 5.10.2** as an external dependency.

JUnit is a testing framework. It allows us to write automated test methods and verify that our Java methods return the expected results. The project uses it to test the order total calculation without manually checking every result.

The dependency is declared in `pom.xml` with test scope because JUnit is needed only while compiling and running tests, not by the application at runtime.

## 3. Run Maven Build Phases

Run each command from the directory containing `pom.xml`:

| Command | Purpose |
|---|---|
| `mvn compile` | Compiles the main Java source code. |
| `mvn test` | Compiles and runs automated tests. |
| `mvn package` | Runs the earlier lifecycle phases and packages the compiled project as a JAR in `target/`. |

Run the commands one by one:

```powershell
mvn compile
mvn test
mvn package
```

A successful command ends with **BUILD SUCCESS**. The JAR should be created under `target/`.

## 4. Debug a Logical Defect

### Problem

Suppose an order contains 3 items and each item costs ₹200. The expected total is ₹600. A logical defect can occur if the program adds the price and quantity instead of multiplying them.

**Defective statement:**

```java
double total = price + quantity;
```

**Corrected statement:**

```java
double total = price * quantity;
```

### Debugging procedure in VS Code

1. Open `OrderCalculator.java`.
2. Set a breakpoint on the calculation statement by clicking in the left margin beside the line number.
3. Open `Main.java` and start debugging using **Run and Debug** (or press F5).
4. When execution pauses, inspect the Variables panel.
5. Check the values of `price`, `quantity`, and `total`.
6. Use **Step Over** to execute the calculation and observe the value assigned to `total`.
7. Identify that addition is being used where multiplication is required.
8. Change the operator from `+` to `*`, save the file, and run again.
9. Confirm that the result for 200 and 3 is 600.

The committed `OrderCalculator.java` contains the corrected implementation. The defective statement above is included to document the debugging exercise; temporarily change the operator to reproduce the defect, then restore the corrected multiplication statement.

### Debugging record

| Item | Observation |
|---|---|
| Input price | 200 |
| Input quantity | 3 |
| Expected result | 600 |
| Defect | Addition was used instead of multiplication. |
| Variable inspection | The calculated total was 203 before correction. |
| Correction | Replaced `+` with `*`. |
| Verified result | 600 |

## 5. Inspect a Stack Trace

Run `StackTraceDemo.java` to generate a stack trace. It deliberately attempts to convert the text `"twenty"` into an integer.

### Example stack trace

The line numbers can differ depending on edits and compiler output.

```text
Exception in thread "main" java.lang.NumberFormatException: For input string: "twenty"
    at java.base/java.lang.NumberFormatException.forInputString(NumberFormatException.java:67)
    at java.base/java.lang.Integer.parseInt(Integer.java:668)
    at java.base/java.lang.Integer.parseInt(Integer.java:786)
    at com.hcl.assignment4.StackTraceDemo.main(StackTraceDemo.java:8)
```

### Analysis

- **Exception type:** `NumberFormatException`.
- **Likely source:** The program passed the non-numeric string `"twenty"` to `Integer.parseInt()`.
- **Location to inspect:** The application line that calls `Integer.parseInt()`, shown in the final stack-trace frame.
- **Next debugging step:** Set a breakpoint before parsing, inspect the input value, and validate that it contains a valid integer before converting it. Handle invalid input with a suitable message or exception handling.

## Output and Test Evidence

Keep your actual terminal screenshots or copied terminal output in the `output/` folder. Capture:

1. `mvn compile` ending with BUILD SUCCESS.
2. `mvn test` ending with BUILD SUCCESS and the test summary.
3. `mvn package` ending with BUILD SUCCESS and the generated JAR in `target/`.
4. Debugger Variables panel showing the incorrect and corrected calculation.
5. The stack trace generated by running `StackTraceDemo`.

**Important:** The output folder contains instructions only until you run the commands on your computer. Add your own actual results; do not present illustrative output as a run performed on your machine.

## Learning Reflection

Complete this section after performing the assignment:

- I learned how Maven organizes a Java project and manages dependencies.
- I understood the purpose of the compile, test, and package phases.
- I practised setting breakpoints and inspecting variables in VS Code.
- I learned how to locate an exception and its source by reading a stack trace.
- **My reflection:** ________________________________________________

## Conclusion

This assignment demonstrates how Maven manages a Java project's build lifecycle, how JUnit supports automated testing, and how IDE debugging and stack-trace analysis help identify and correct program defects.
