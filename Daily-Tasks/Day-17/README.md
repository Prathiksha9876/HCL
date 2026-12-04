# Day 17 — Maven, Gson, Dependency Tree, and Profiles

## Learning Objectives

- Create and run a Java Maven project.
- Add Gson and parse a JSON string into a Java object.
- Inspect project dependencies using Maven's dependency tree.
- Identify a transitive dependency.
- Configure and activate `dev` and `prod` Maven profiles.

## Project Structure

```text
Day-17/
├── README.md
├── code/
│   └── GsonProfileDemo/
│       ├── pom.xml
│       └── src/
│           ├── main/
│           │   ├── java/com/hcl/day17/
│           │   │   ├── Main.java
│           │   │   └── Student.java
│           │   └── resources/
│           │       └── application.properties
│           └── test/
│               └── java/com/hcl/day17/
│                   └── StudentTest.java
└── output/
    └── README.md
```

## Task 1 — Create a Maven Project and Parse JSON Using Gson

Gson is a Java library used to convert JSON data into Java objects and Java objects into JSON.

The project uses Gson to parse a JSON string containing a student's name, age, and course.

### Important code

- `Student.java`: Java class that represents the JSON data.
- `Main.java`: Uses Gson's `fromJson()` method to convert JSON into a Student object.
- `pom.xml`: Declares Gson as a Maven dependency.

### Run the project

Open a terminal inside `code/GsonProfileDemo` and run:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.hcl.day17.Main" -Pdev
```

The application prints the active environment and parsed student details.

## Task 2 — Maven Dependency Tree

Run:

```bash
mvn dependency:tree
```

The project includes JUnit Jupiter as a test dependency so that the dependency tree demonstrates a transitive dependency.

### Transitive dependency identified

`junit-platform-commons` is brought into the project through `junit-jupiter` (through its JUnit Jupiter API dependency). It is not declared directly in this project's `pom.xml`; Maven resolves it because another dependency requires it.

Gson is declared directly as the JSON library. The dependency tree shows the complete resolved dependency hierarchy.

## Task 3 — Create and Run dev and prod Profiles

A Maven profile allows a build to use different configuration values without changing the source code.

The `pom.xml` defines:

| Profile | Property | Value |
|---|---|---|
| dev | `app.environment` | `development` |
| prod | `app.environment` | `production` |

The property is filtered into `application.properties` during the Maven resource-processing phase. The Java application reads that generated property at runtime.

Run the development profile:

```bash
mvn clean package -Pdev
mvn exec:java -Dexec.mainClass="com.hcl.day17.Main" -Pdev
```

Run the production profile:

```bash
mvn clean package -Pprod
mvn exec:java -Dexec.mainClass="com.hcl.day17.Main" -Pprod
```

The environment printed by the application should change according to the selected profile.

## Key Concepts

- **Dependency:** An external library required by a project.
- **Transitive dependency:** A library that Maven includes because one of your declared dependencies needs it.
- **Maven profile:** A named set of build configuration values that can be activated when running Maven.
- **Resource filtering:** Maven replaces placeholders in resource files with configured property values.

## Output Evidence

Run the commands on your computer and save the actual terminal output in the `output/` folder. Do not treat sample output as proof that the commands were executed.

See [output/README.md](output/README.md) for the evidence to capture.

## Conclusion

This task demonstrates how Maven manages external libraries, resolves transitive dependencies, and supports different build environments through profiles. It also demonstrates parsing JSON data into Java objects using Gson.
