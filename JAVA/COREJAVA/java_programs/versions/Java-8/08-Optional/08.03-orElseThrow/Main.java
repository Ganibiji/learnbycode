import java.util.NoSuchElementException;
import java.util.Optional;

public class Main {
    // A domain-specific exception
    static class OrderNotFound extends RuntimeException {
        OrderNotFound(String id) { super("Order " + id + " not found"); }
    }

    public static void main(String[] args) {
        Optional<String> missing = Optional.empty();

        try {
            missing.orElseThrow(() -> new OrderNotFound("A-17"));   // domain exception
        } catch (OrderNotFound e) {
            System.out.println(e.getMessage());
        }

        try {
            missing.orElseThrow();                                  // Java 10, clearer than get()
        } catch (NoSuchElementException e) {
            System.out.println(e.getMessage());
        }
        // With a value present, orElseThrow simply returns it
        System.out.println(Optional.of(5).orElseThrow() + 1);
    }
}
