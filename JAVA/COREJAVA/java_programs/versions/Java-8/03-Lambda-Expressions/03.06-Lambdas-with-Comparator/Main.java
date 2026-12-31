import java.util.*;

public class Main {
    // Immutable data holder for the example
    record Employee(String name, String dept, int salary) {}

    public static void main(String[] args) {
        // A mutable list, because it is sorted in place
        List<Employee> staff = new ArrayList<>(List.of(
                new Employee("Asha", "IT", 90_000),
                new Employee("Ravi", "HR", 60_000),
                new Employee("Meena", "IT", 75_000),
                new Employee("John", "HR", 72_000)));

        // 1. Raw lambda. Integer.compare avoids the overflow bug of 'a - b'.
        staff.sort((a, b) -> Integer.compare(a.salary(), b.salary()));
        System.out.println("By salary: " + names(staff));

        // 2. Key extractor.
        staff.sort(Comparator.comparing(e -> e.name()));
        System.out.println("By name:   " + names(staff));

        // 3. Composed: department ascending, then salary descending.
        staff.sort(Comparator.comparing(Employee::dept)
                .thenComparing(Comparator.comparingInt(Employee::salary).reversed()));
        System.out.println("Dept/pay:  " + names(staff));
    }

    static List<String> names(List<Employee> list) {
        return list.stream().map(Employee::name).toList();
    }
}
