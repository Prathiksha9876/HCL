# Assignment 08 – Backend Testing

## What I worked on
I created a small Student Management REST API and tested it using JUnit 5, parameterized tests, Mockito, and MockMvc.

## Folder structure
```
Assignment-08/
├── README.md
├── pom.xml
├── src/main/java/com/hcl/assignment08/
│   ├── Assignment08Application.java
│   ├── controller/StudentController.java
│   ├── model/Student.java
│   ├── repository/StudentRepository.java
│   ├── repository/InMemoryStudentRepository.java
│   └── service/StudentService.java
├── src/test/java/com/hcl/assignment08/
│   ├── service/StudentServiceTest.java
│   ├── service/GradeCalculatorTest.java
│   └── controller/StudentControllerTest.java
└── output/test-and-quality-commands.md
```

## 1. JUnit 5 unit tests
I tested the student service separately from the REST layer. The tests cover adding a student, retrieving a student, and rejecting invalid marks.

## 2. Parameterized boundary tests
I used `@ParameterizedTest` and `@CsvSource` for marks 0, 49, 50, 74, 75, and 100.

Grade rules:
- 75–100: A
- 50–74: B
- 0–49: C
- Marks outside 0–100 are invalid.

## 3. Mockito
I used `@Mock` for StudentRepository and `@InjectMocks` for StudentService. This isolates service tests from a real database. I also verified repository interactions.

## 4. MockMvc
I used `@WebMvcTest` and `MockMvc` to send a GET request to `/students/1` and verify the HTTP status and JSON response without starting a real web server.

## 5. Code coverage
JaCoCo is configured in `pom.xml`.

```bash
mvn clean test
mvn verify
```
Open `target/site/jacoco/index.html`.

Coverage tells me which lines and branches were executed. It does not prove that the application is correct, that assertions are meaningful, or that every possible scenario was tested. High coverage does not guarantee bug-free code.

## 6. Code-quality scan
I configured Checkstyle using Google Java Style rules.

```bash
mvn checkstyle:check
```

I classify findings by impact:
- High: security, serious reliability, or incorrect behavior risk.
- Medium: maintainability problems or defects that may be hidden by poor practices.
- Low: formatting, naming, and readability issues.

A style violation is not automatically a runtime defect. I review findings before assigning severity and do not claim a clean scan unless it has been run.

## Run the project
Requirements: JDK 17+ and Maven 3.8+.

```bash
mvn clean test
mvn verify
mvn checkstyle:check
mvn spring-boot:run
``

Endpoint: `GET http://localhost:8080/students/1`

The sample uses an in-memory repository, so no database setup is required.