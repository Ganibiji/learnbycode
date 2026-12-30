import java.util.*;

public class Main {
    record Employee(int id, String name, int salary) implements Comparable<Employee> {
        @Override public int compareTo(Employee o) {            // the ONE natural order
            return Integer.compare(id, o.id);
        }
    }

    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>(List.of(
                new Employee(3, "Chen", 50), new Employee(1, "Asha", 70), new Employee(2, "Ben", 60)));

        // Natural order (by id), then a custom order (by salary)
        Collections.sort(list);
        System.out.println(list.stream().map(Employee::name).toList());

        list.sort(Comparator.comparingInt(Employee::salary));   // any number of external orders
        System.out.println(list.stream().map(Employee::name).toList());

        // Overflow bug when subtracting
        Comparator<Integer> wrong = (a, b) -> a - b;
        System.out.println(wrong.compare(Integer.MAX_VALUE, -1) > 0);
        System.out.println(Integer.compare(Integer.MAX_VALUE, -1) > 0);
    }
}
