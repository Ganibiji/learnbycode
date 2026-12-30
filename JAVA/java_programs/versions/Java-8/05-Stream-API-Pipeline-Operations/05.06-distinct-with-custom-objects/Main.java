import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    // distinct() cannot see that two of these are equal
    static class Broken {                           // no equals/hashCode
        final String email;
        Broken(String email) { this.email = email; }
    }

    // Overriding equals and hashCode makes distinct() work
    static class Fixed {
        final String email;
        Fixed(String email) { this.email = email; }
        @Override public boolean equals(Object o) {
            return o instanceof Fixed f && email.equals(f.email);
        }
        @Override public int hashCode() { return email.hashCode(); }
    }

    record Contact(String name, String email) {}

    public static void main(String[] args) {
        // Prints 2, then 1
        System.out.println(Stream.of(new Broken("a@x"), new Broken("a@x")).distinct().count());
        System.out.println(Stream.of(new Fixed("a@x"), new Fixed("a@x")).distinct().count());

        // Distinct by ONE property: keep the first per key with toMap
        List<Contact> contacts = List.of(new Contact("Asha", "a@x"),
                new Contact("Asha K", "a@x"), new Contact("Ben", "b@x"));
        Collection<Contact> unique = contacts.stream()
                .collect(Collectors.toMap(Contact::email, Function.identity(),
                        (first, second) -> first, LinkedHashMap::new))
                .values();
        unique.forEach(System.out::println);
    }
}
