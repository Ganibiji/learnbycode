import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        // WRONG: ArrayList is not thread safe. Items can be lost or an exception thrown.
        // List<Integer> bad = new ArrayList<>();
        // IntStream.range(0, 10_000).parallel().forEach(bad::add);

        // RIGHT: let the collector manage the containers
        List<Integer> good = IntStream.range(0, 10_000).parallel().boxed().collect(Collectors.toList());
        System.out.println(good.size() + " items, in order: " + (good.get(9_999) == 9_999));

        // WRONG: subtraction is not associative, so grouping changes the answer
        int sequential = IntStream.rangeClosed(1, 100).reduce(0, (a, b) -> a - b);
        int parallel = IntStream.rangeClosed(1, 100).parallel().reduce(0, (a, b) -> a - b);
        System.out.println("subtraction agrees: " + (sequential == parallel));

        // forEach ignores encounter order in parallel; forEachOrdered keeps it
        StringBuilder ordered = new StringBuilder();
        "abcdefgh".chars().parallel().forEachOrdered(c -> ordered.append((char) c));
        System.out.println(ordered);
    }
}
