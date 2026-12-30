import java.util.*;
import java.util.stream.Stream;

public class Main {
    record P(String name, int score) {}

    public static void main(String[] args) {
        // Natural order, then reverse order
        System.out.println(Stream.of(5, 1, 4).sorted().toList());
        System.out.println(Stream.of(5, 1, 4).sorted(Comparator.reverseOrder()).toList());

        // Sort by score (highest first), then by name
        List<P> players = List.of(new P("Zed", 90), new P("Amy", 85), new P("Bob", 90));
        System.out.println(players.stream()
                .sorted(Comparator.comparingInt(P::score).reversed().thenComparing(P::name))
                .toList());

        // Nulls go to the end instead of causing an exception
        System.out.println(Stream.of("b", null, "a")
                .sorted(Comparator.nullsLast(Comparator.naturalOrder()))
                .toList());

        // Sort by length, then alphabetically
        System.out.println(Stream.of("banana", "kiwi", "apple")
                .sorted(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()))
                .toList());
    }
}
