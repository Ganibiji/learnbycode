import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        // The ways to create an Optional
        System.out.println(Optional.of("java"));
        System.out.println(Optional.ofNullable(null));
        System.out.println(Optional.ofNullable("jdk"));
        System.out.println(Optional.empty().isPresent());

        try {
            Optional.of(null);                      // of() demands a value
        } catch (NullPointerException e) {
            System.out.println("Optional.of(null) throws NPE");
        }

        Optional<String> name = Optional.of("asha");
        // Run code only when a value is there
        name.ifPresent(n -> System.out.println("hello " + n));
        Optional.empty().ifPresentOrElse(
                v -> System.out.println("value"),
                () -> System.out.println("nothing there"));      // Java 9
    }
}
