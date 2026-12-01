import java.math.BigDecimal;
import java.util.*;

/**
 * Day 8 - Collections Framework Part 2
 * Demonstrates Map implementations, Comparable, Comparator,
 * frequency counting with Map.merge(), and equals/hashCode.
 */
public class EmployeeDirectory {
    static final class Employee implements Comparable<Employee> {
        private final int id;
        private final String name;
        private final String department;
        private final BigDecimal salary;

        Employee(int id, String name, String department, String salary) {
            this.id = id;
            this.name = Objects.requireNonNull(name);
            this.department = Objects.requireNonNull(department);
            this.salary = new BigDecimal(salary);
        }
        int getId() { return id; }
        String getName() { return name; }
        String getDepartment() { return department; }
        BigDecimal getSalary() { return salary; }

        @Override
        public int compareTo(Employee other) {
            return Integer.compare(this.id, other.id);
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Employee)) return false;
            Employee other = (Employee) obj;
            return id == other.id;
        }
        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }
        @Override
        public String toString() {
            return String.format(Locale.ROOT,
                "ID=%d, Name=%s, Dept=%s, Salary=Rs.%s",
                id, name, department, salary.toPlainString());
        }
    }

    // Deliberately incorrect: equals() is overridden but hashCode() is not.
    static final class BrokenEmployee {
        private final int id;
        BrokenEmployee(int id) { this.id = id; }
        @Override
        public boolean equals(Object obj) {
            return obj instanceof BrokenEmployee
                && id == ((BrokenEmployee) obj).id;
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee(104, "Anu", "Front Desk", "42000"),
            new Employee(101, "Bala", "Admin", "65000"),
            new Employee(103, "Charan", "Front Desk", "48000"),
            new Employee(102, "Divya", "Housekeeping", "39000"),
            new Employee(105, "Esha", "Admin", "72000"),
            new Employee(106, "Farhan", "Housekeeping", "41000")
        );

        Map<Integer, Employee> employeeById = new HashMap<>();
        for (Employee employee : employees) employeeById.put(employee.getId(), employee);
        System.out.println("HASHMAP LOOKUP (ID 103)");
        System.out.println(employeeById.get(103));

        Map<Integer, String> insertionOrder = new LinkedHashMap<>();
        for (Employee employee : employees)
            insertionOrder.put(employee.getId(), employee.getName());
        System.out.println("\nLINKEDHASHMAP INSERTION ORDER");
        insertionOrder.forEach((id, name) -> System.out.println(id + " -> " + name));

        Map<String, Integer> departmentCounts = new HashMap<>();
        for (Employee employee : employees)
            departmentCounts.merge(employee.getDepartment(), 1, Integer::sum);
        System.out.println("\nDEPARTMENT FREQUENCY");
        departmentCounts.forEach((department, count) ->
            System.out.println(department + " = " + count));

        Map<String, List<String>> departmentReport = new TreeMap<>();
        for (Employee employee : employees) {
            departmentReport.computeIfAbsent(employee.getDepartment(),
                key -> new ArrayList<>()).add(employee.getName());
        }
        System.out.println("\nTREEMAP DEPARTMENT REPORT");
        departmentReport.forEach((department, names) ->
            System.out.println(department + " -> " + names));

        List<Employee> byId = new ArrayList<>(employees);
        Collections.sort(byId);
        System.out.println("\nCOMPARABLE - EMPLOYEES BY ID");
        byId.forEach(System.out::println);

        Comparator<Employee> bySalaryThenName =
            Comparator.comparing(Employee::getSalary).reversed()
                .thenComparing(Employee::getName);
        System.out.println("\nTOP 5 SALARIES");
        employees.stream().sorted(bySalaryThenName).limit(5)
            .forEach(System.out::println);

        Comparator<Employee> byDepartmentThenSalary =
            Comparator.comparing(Employee::getDepartment)
                .thenComparing(Employee::getSalary, Comparator.reverseOrder());
        System.out.println("\nSORTED BY DEPARTMENT, THEN SALARY DESC");
        employees.stream().sorted(byDepartmentThenSalary)
            .forEach(System.out::println);

        Employee first = new Employee(201, "Gita", "Admin", "50000");
        Employee sameId = new Employee(201, "Gita Updated", "Front Desk", "51000");
        Set<Employee> correctSet = new HashSet<>();
        correctSet.add(first);
        System.out.println("\nEQUALS/HASHCODE CONTRACT (CORRECT)");
        System.out.println("first.equals(sameId) = " + first.equals(sameId));
        System.out.println("same hashCode = " + (first.hashCode() == sameId.hashCode()));
        System.out.println("HashSet contains sameId = " + correctSet.contains(sameId));

        BrokenEmployee broken1 = new BrokenEmployee(301);
        BrokenEmployee broken2 = new BrokenEmployee(301);
        Set<BrokenEmployee> brokenSet = new HashSet<>();
        brokenSet.add(broken1);
        System.out.println("\nMISSING HASHCODE BUG DEMO (INCORRECT CLASS)");
        System.out.println("broken1.equals(broken2) = " + broken1.equals(broken2));
        System.out.println("HashSet contains equal object = " + brokenSet.contains(broken2));
        System.out.println("Explanation: equals() says true, but inherited identity-based hashCode() can place the objects in different hash buckets.");
        System.out.println("Fix: override hashCode() using the same fields used by equals().");
    }
}
