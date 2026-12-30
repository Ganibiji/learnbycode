import java.util.Optional;

public class Main {
    static Optional<String> findUser(int id) {
        return id == 1 ? Optional.of("asha") : Optional.empty();
    }

    public static void main(String[] args) {
        // map runs only when a value is present
        System.out.println(findUser(1).map(String::toUpperCase).orElse("none"));
        System.out.println(findUser(2).map(String::toUpperCase).orElse("none"));
        findUser(1).ifPresent(u -> System.out.println("found " + u));
    }
}
