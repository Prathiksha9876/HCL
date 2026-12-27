# Commands I used for testing and quality checks

Run these commands from the Assignment-08 project folder.

## Run JUnit tests
```bash
mvn clean test
```

## Generate JaCoCo coverage report
```bash
mvn verify
```
Open `target/site/jacoco/index.html`.

## Run Checkstyle
```bash
mvn checkstyle:check
```
Review each finding and classify it by its actual impact as High, Medium, or Low. Style warnings alone do not mean the application has a functional bug.

## Start the application
```bash
mvn spring-boot:run
```

Try `GET http://localhost:8080/students/1`.
