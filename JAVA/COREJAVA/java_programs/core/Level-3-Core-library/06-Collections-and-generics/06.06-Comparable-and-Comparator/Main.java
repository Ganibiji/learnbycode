import java.util.*;

public class Main {
    record Student(String name, int marks) implements Comparable<Student> {
        public int compareTo(Student other) { return name.compareTo(other.name); }
    }

    public static void main(String[] args) {
        List<Student> list = new ArrayList<>(List.of(new Student("Ravi", 92), new Student("Asha", 81)));
        // Natural order: by name
        Collections.sort(list);
        System.out.println(list);
        // Another order: by marks, highest first
        list.sort(Comparator.comparingInt(Student::marks).reversed());
        System.out.println(list);
    }
}
