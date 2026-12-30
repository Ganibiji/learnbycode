import java.util.*;
import java.util.function.*;

public class Main {
    // Input, output and a validation rule
    record Signup(String email, int age, String country) {}
    record Account(String username, String region) {}
    record Rule<T>(String message, Predicate<T> isValid) {}

    // Rules are data, so adding one does not change the logic
    static final List<Rule<Signup>> RULES = List.of(
            new Rule<>("email must contain @", s -> s.email().contains("@")),
            new Rule<>("age must be 18+", s -> s.age() >= 18),
            new Rule<>("country required", s -> !s.country().isBlank()));

    // Converts a valid signup into an account
    static final Function<Signup, Account> TO_ACCOUNT = s -> new Account(
            s.email().substring(0, s.email().indexOf('@')),
            s.country().toUpperCase());

    // Collects the message of every rule that fails
    static <T> List<String> validate(T value, List<Rule<T>> rules) {
        return rules.stream().filter(r -> !r.isValid().test(value)).map(Rule::message).toList();
    }

    public static void main(String[] args) {
        // One good request and one bad request
        for (Signup request : List.of(new Signup("asha@acme.com", 29, "in"),
                                      new Signup("bad-address", 15, " "))) {
            List<String> errors = validate(request, RULES);
            System.out.println(errors.isEmpty() ? TO_ACCOUNT.apply(request) : "Rejected: " + errors);
        }
    }
}
