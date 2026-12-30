import java.util.*;

public class Main {
    record Order(String id, List<String> items) {}

    public static void main(String[] args) {
        // Each order holds its own list of items
        List<Order> orders = List.of(
                new Order("O1", List.of("pen", "ink")),
                new Order("O2", List.of()),
                new Order("O3", List.of("paper", "pen")));

        // map: 3 orders -> 3 lists (a nested structure)
        List<List<String>> nested = orders.stream().map(Order::items).toList();
        System.out.println("map     " + nested);

        // flatMap: 3 orders -> 4 items (flat). Empty lists simply disappear.
        List<String> flat = orders.stream().flatMap(o -> o.items().stream()).toList();
        System.out.println("flatMap " + flat);

        // flatMap keeping the parent: pair each item with its order id
        System.out.println(orders.stream()
                .flatMap(o -> o.items().stream().map(item -> o.id() + ":" + item))
                .toList());

        // mapMulti (Java 16): push zero or more results without creating a stream per element
        List<String> multi = orders.stream()
                .<String>mapMulti((o, sink) -> o.items().forEach(sink))
                .distinct()
                .toList();
        System.out.println("mapMulti " + multi);
    }
}
