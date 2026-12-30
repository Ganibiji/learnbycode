import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        // Many different ways to create a stream
        show("collection", List.of(1, 2, 3).stream());
        show("array     ", Arrays.stream(new String[]{"a", "b"}));
        show("values    ", Stream.of("x", "y", "z"));
        show("empty     ", Stream.empty());
        show("nullable  ", Stream.ofNullable(null));                      // Java 9
        show("range     ", IntStream.range(0, 4).boxed());                // end exclusive
        show("closed    ", IntStream.rangeClosed(1, 4).boxed());          // end inclusive
        show("iterate   ", Stream.iterate(1, n -> n * 2).limit(5));       // infinite, so limit
        show("iterate-if", Stream.iterate(1, n -> n < 40, n -> n * 3));   // Java 9
        show("generate  ", Stream.generate(() -> "ha").limit(3));
        show("chars     ", "java".chars().mapToObj(c -> (char) c));
        show("regex     ", Pattern.compile("[,;]").splitAsStream("a,b;c"));
        show("lines     ", "one\ntwo".lines());                           // Java 11
        show("map       ", new TreeMap<>(Map.of("k1", 1, "k2", 2)).entrySet().stream());
        show("builder   ", Stream.<String>builder().add("p").add("q").build());
        show("concat    ", Stream.concat(Stream.of(1), Stream.of(2)));
    }

    // Collects the stream into a list and prints it
    static <T> void show(String label, Stream<T> stream) {
        System.out.println(label + " " + stream.toList());
    }
}
