import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<String> words = List.of("delta", "alpha", "charlie", "alpha");

        // Collect into a list, then into other shapes
        List<String> list = words.stream().collect(Collectors.toList());     // mutable in practice
        list.add("echo");
        System.out.println(list);

        var result1 = words.stream().collect(Collectors.toCollection(TreeSet::new));
        System.out.println(result1);
        var result2 = words.stream().collect(Collectors.joining(", ", "[", "]"));
        System.out.println(result2);

        IntSummaryStatistics stats = words.stream().collect(Collectors.summarizingInt(String::length));
        System.out.println("min=" + stats.getMin() + " max=" + stats.getMax() + " avg=" + stats.getAverage());

        // teeing: two collectors over one pass
        String range = Stream.of(4, 9, 1).collect(Collectors.teeing(
                Collectors.minBy(Comparator.<Integer>naturalOrder()),
                Collectors.maxBy(Comparator.<Integer>naturalOrder()),
                (min, max) -> min.get() + ".." + max.get()));
        System.out.println(range);

        // Stream.toList() (Java 16) is unmodifiable
        try {
            words.stream().toList().add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("Stream.toList() is unmodifiable");
        }
    }
}
