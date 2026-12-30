import java.util.Optional;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        // findFirst stops at the first match
        Optional<String> first = java.util.stream.Stream.of("kiwi", "apple", "avocado")
                .filter(s -> s.startsWith("a"))
                .findFirst();
        System.out.println("findFirst: " + first.orElse("none"));

        // Even in parallel, findFirst returns the first in encounter order
        System.out.println("parallel findFirst: "
                + IntStream.range(0, 10_000).parallel().filter(n -> n > 500).findFirst().getAsInt());

        // findAny only promises SOME element matching the filter
        int any = IntStream.range(0, 10_000).parallel().filter(n -> n > 500).findAny().getAsInt();
        System.out.println("parallel findAny returned a match: " + (any > 500));
    }
}
