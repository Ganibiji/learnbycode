import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    record Student(String name, int marks) {}

    public static void main(String[] args) {
        List<Student> students = List.of(new Student("Asha", 81), new Student("Ben", 32), new Student("Chen", 67));

        // Splits the students into two groups: true and false
        var result1 = students.stream().collect(Collectors.partitioningBy(
                s -> s.marks() >= 40, Collectors.mapping(Student::name, Collectors.toList())));
        System.out.println(result1);

        var result2 = students.stream().collect(Collectors.partitioningBy(
                s -> s.marks() >= 75, Collectors.counting()));
        System.out.println(result2);

        // Both keys exist even when one side is empty
        var result3 = Stream.of(1, 3).collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(result3);
        // groupingBy only creates keys it has seen
        var result4 = Stream.of(1, 3).collect(Collectors.groupingBy(n -> n % 2 == 0));
        System.out.println(result4);
    }
}
