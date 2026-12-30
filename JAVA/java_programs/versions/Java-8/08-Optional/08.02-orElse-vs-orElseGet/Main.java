import java.util.Optional;

public class Main {
    // Prints a message so you can see when it is called
    static String loadDefault() {
        System.out.println("  loadDefault() executed");
        return "default";
    }

    public static void main(String[] args) {
        Optional<String> present = Optional.of("cached");

        System.out.println("orElse on a present value:");
        // orElse evaluates its argument even when the value exists
        System.out.println(present.orElse(loadDefault()));

        System.out.println("orElseGet on a present value:");
        // orElseGet calls the method only when the Optional is empty
        System.out.println(present.orElseGet(Main::loadDefault));

        System.out.println("orElseGet on empty:");
        System.out.println(Optional.<String>empty().orElseGet(Main::loadDefault));
    }
}
