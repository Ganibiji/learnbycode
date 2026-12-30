import java.util.Objects;

public class Main {
    static final class PersonPojo {                 // everything by hand
        private final String name;
        private final int age;
        PersonPojo(String name, int age) { this.name = name; this.age = age; }
        public String getName() { return name; }
        public int getAge() { return age; }
        @Override public boolean equals(Object o) {
            return this == o || o instanceof PersonPojo p && age == p.age && Objects.equals(name, p.name);
        }
        @Override public int hashCode() { return Objects.hash(name, age); }
        @Override public String toString() { return "PersonPojo[name=" + name + ", age=" + age + "]"; }
    }

    record Person(String name, int age) {}          // the same contract

    public static void main(String[] args) {
        // Both print and compare the same way
        System.out.println(new PersonPojo("Asha", 30));
        System.out.println(new Person("Asha", 30));
        System.out.println(new PersonPojo("A", 1).equals(new PersonPojo("A", 1)));
        System.out.println(new Person("A", 1).equals(new Person("A", 1)));
    }
}
