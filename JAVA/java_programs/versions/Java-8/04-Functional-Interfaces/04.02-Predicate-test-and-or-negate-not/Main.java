import java.util.List;
import java.util.function.Predicate;

public class Main {
    record User(String name, int age, boolean active, String role) {}

    public static void main(String[] args) {
        // Small reusable conditions
        Predicate<User> adult  = u -> u.age() >= 18;
        Predicate<User> active = User::active;
        Predicate<User> admin  = u -> "ADMIN".equals(u.role());

        List<User> users = List.of(
                new User("Asha", 30, true, "ADMIN"),
                new User("Bala", 16, true, "USER"),
                new User("Chen", 45, false, "USER"),
                new User("Dia", 22, true, "USER"));

        // Combine the conditions without writing new loops
        show("test adult      ", users, adult);
        show("and             ", users, adult.and(active));
        show("or              ", users, admin.or(adult.negate()));
        show("Predicate.not   ", users, Predicate.not(active));          // Java 11
        System.out.println("isEqual: " + Predicate.isEqual("a").test("a"));
    }

    // Prints the names of the users that pass the rule
    static void show(String label, List<User> users, Predicate<User> rule) {
        System.out.println(label + users.stream().filter(rule).map(User::name).toList());
    }
}
