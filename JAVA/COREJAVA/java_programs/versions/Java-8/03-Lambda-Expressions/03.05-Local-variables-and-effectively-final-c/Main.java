import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Main {
    // A field, which a lambda is allowed to change
    private int instanceCounter = 0;

    void demo() {
        String prefix = "order-";            // effectively final: assigned once
        // Each Supplier remembers its own prefix and id
        List<Supplier<String>> makers = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            // int i changes, so copy it into a fresh effectively final variable.
            final int id = i;
            makers.add(() -> prefix + id);
            // makers.add(() -> prefix + i);  // does NOT compile
        }
        // Run the stored lambdas later, after the loop has finished
        makers.forEach(m -> System.out.println(m.get()));

        // Fields are not captured by value: the lambda captures 'this'.
        Runnable increment = () -> instanceCounter++;
        increment.run();
        increment.run();
        System.out.println("instanceCounter = " + instanceCounter);

        // The reference is final, the object it points to may still change.
        List<String> log = new ArrayList<>();
        Runnable record = () -> log.add("ran");
        record.run();
        System.out.println(log);
    }

    public static void main(String[] args) {
        new Main().demo();
    }
}
