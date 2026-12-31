import java.util.Objects;
import java.util.function.*;

public class Main {
    static class Greeter {
        // Prints when an object is built, so the timing is visible
        Greeter() { System.out.println("  Greeter created"); }
        String greet(String n) { return "hi " + n; }
    }

    public static void main(String[] args) {
        System.out.println("method reference:");
        Function<String, String> ref = new Greeter()::greet;            // created now, once

        System.out.println("lambda:");
        Function<String, String> lambda = n -> new Greeter().greet(n);  // created per call

        System.out.println("calling");
        ref.apply("a"); ref.apply("b");
        lambda.apply("c"); lambda.apply("d");

        Greeter none = null;
        try {
            Function<String, String> bad = none::greet;                 // fails immediately
        } catch (NullPointerException e) {
            System.out.println("NPE when the reference is created");
        }
        Function<String, String> later = n -> Objects.requireNonNull(none).greet(n);
        System.out.println("lambda created without error");

        // Only a lambda can adapt or add arguments
        Function<Integer, Integer> plusOne = x -> Math.addExact(x, 1);
        System.out.println(plusOne.apply(41));
    }
}
