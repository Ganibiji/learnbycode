import java.util.*;
import java.util.function.Consumer;

public class Main {
    // A small mutable object for the consumers to change
    static class Order {
        final String id;
        String status = "NEW";
        Order(String id) { this.id = id; }
    }

    public static void main(String[] args) {
        List<String> audit = new ArrayList<>();

        // Each consumer does one side effect
        Consumer<Order> approve = o -> o.status = "APPROVED";
        Consumer<Order> record = o -> audit.add(o.id + " -> " + o.status);
        Consumer<Order> notify = o -> System.out.println("Mail sent for " + o.id);

        // andThen runs them in order for the same order
        Consumer<Order> workflow = approve.andThen(record).andThen(notify);
        List.of(new Order("A1"), new Order("A2")).forEach(workflow);

        System.out.println(audit);

        // If a step throws, the steps after it are skipped.
        Consumer<String> boom = s -> { throw new IllegalStateException("boom"); };
        try {
            boom.andThen(s -> System.out.println("never printed")).accept("x");
        } catch (IllegalStateException e) {
            System.out.println("caught " + e.getMessage());
        }
    }
}
