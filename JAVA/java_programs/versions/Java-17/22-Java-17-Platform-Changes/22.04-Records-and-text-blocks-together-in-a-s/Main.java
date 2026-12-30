import java.util.List;
import java.util.stream.Collectors;

public class Main {
    record Employee(String name, String dept, int salary) {
        // One record as JSON
        String toJson() {
            return """
                    {"name":"%s","dept":"%s","salary":%d}""".formatted(name, dept, salary);
        }
    }

    // The list wrapped in a response object
    static String response(List<Employee> list) {
        return """
                {
                  "count": %d,
                  "items": [
                    %s
                  ]
                }
                """.formatted(list.size(),
                list.stream().map(Employee::toJson).collect(Collectors.joining(",\n    ")));
    }

    public static void main(String[] args) {
        System.out.print(response(List.of(new Employee("Asha", "IT", 90), new Employee("Ben", "HR", 60))));
    }
}
