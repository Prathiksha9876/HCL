# Day 17 — Output Evidence

Run the following commands from the `code/GsonProfileDemo` directory and save your actual terminal output or screenshots in this folder.

## 1. Compile and test

```bash
mvn clean test
```

Capture the successful build and test summary.

## 2. Dependency tree

```bash
mvn dependency:tree
```

Capture the dependency hierarchy and highlight the transitive dependency `junit-platform-commons` under the JUnit Jupiter dependency chain.

## 3. Development profile

```bash
mvn clean package -Pdev
mvn exec:java -Dexec.mainClass="com.hcl.day17.Main" -Pdev
```

Expected environment value: `development`.

## 4. Production profile

```bash
mvn clean package -Pprod
mvn exec:java -Dexec.mainClass="com.hcl.day17.Main" -Pprod
```

Expected environment value: `production`.

## 5. JSON parsing

Both profile runs should also display the parsed student details:

```text
Student{name='Ananya', age=22, course='Java Full Stack'}
```

**Important:** These are instructions and expected values, not recorded execution results. Add screenshots or copied terminal output after running the commands on your computer.
