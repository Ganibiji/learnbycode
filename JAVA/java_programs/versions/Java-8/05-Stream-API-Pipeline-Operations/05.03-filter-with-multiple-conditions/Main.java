import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {
    record Order(int id, String city, double amount, boolean paid) {}

    public static void main(String[] args) {
        // Sample orders
        List<Order> orders = List.of(
                new Order(1, "Pune", 1200, true),
                new Order(2, "Delhi", 300, true),
                new Order(3, "Pune", 800, false),
                new Order(4, "Pune", 650, true));

        // 1. Compound condition
        show(orders, o -> o.city().equals("Pune") && o.amount() > 500 && o.paid());

        // 2. Chained filters: reads top to bottom, same result
        System.out.println(orders.stream()
                .filter(o -> o.city().equals("Pune"))
                .filter(o -> o.amount() > 500)
                .filter(Order::paid)
                .map(o -> String.valueOf(o.id()))
                .collect(Collectors.joining(",")));

        // 3. Criteria assembled at run time (like a search screen)
        List<Predicate<Order>> chosen = new ArrayList<>();
        chosen.add(o -> o.amount() > 500);
        chosen.add(o -> !o.paid());
        show(orders, chosen.stream().reduce(o -> true, Predicate::and));
    }

    static void show(List<Order> orders, Predicate<Order> rule) {
        // Prints the ids of the matching orders
        System.out.println(orders.stream().filter(rule).map(o -> "" + o.id()).collect(Collectors.joining(",")));
    }
}
