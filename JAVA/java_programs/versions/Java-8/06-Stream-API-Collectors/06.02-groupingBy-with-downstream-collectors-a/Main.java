import java.util.*;
import java.util.stream.Collectors;

public class Main {
    record Emp(String name, String dept, String city, int salary) {}
    record Key(String dept, String city) {}

    public static void main(String[] args) {
        // Sample employees
        List<Emp> emps = List.of(
                new Emp("Asha", "IT", "Pune", 90), new Emp("Ben", "IT", "Delhi", 70),
                new Emp("Chen", "HR", "Pune", 60), new Emp("Dia", "IT", "Pune", 80));

        // Names per department (TreeMap for a stable order)
        var result1 = emps.stream().collect(Collectors.groupingBy(
                Emp::dept, TreeMap::new, Collectors.mapping(Emp::name, Collectors.toList())));
        System.out.println(result1);

        // Count and total per department
        var result2 = emps.stream().collect(Collectors.groupingBy(
                Emp::dept, TreeMap::new, Collectors.counting()));
        System.out.println(result2);
        var result3 = emps.stream().collect(Collectors.groupingBy(
                Emp::dept, TreeMap::new, Collectors.summingInt(Emp::salary)));
        System.out.println(result3);

        // Two fields, nested maps
        var result4 = emps.stream().collect(Collectors.groupingBy(Emp::dept, TreeMap::new,
                Collectors.groupingBy(Emp::city, TreeMap::new,
                        Collectors.mapping(Emp::name, Collectors.toList()))));
        System.out.println(result4);

        // Two fields, composite key: one flat map
        Map<Key, Double> avg = emps.stream().collect(Collectors.groupingBy(
                e -> new Key(e.dept(), e.city()),
                () -> new TreeMap<>(Comparator.comparing(Key::dept).thenComparing(Key::city)),
                Collectors.averagingInt(Emp::salary)));
        avg.forEach((k, v) -> System.out.println(k.dept() + "/" + k.city() + " " + v));
    }
}
