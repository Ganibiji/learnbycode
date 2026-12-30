import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        var words = List.of("banana", "kiwi", "apple", "fig");
        // Filter, transform, sort, then collect
        System.out.println(words.stream()
                .filter(w -> w.length() > 3)
                .map(String::toUpperCase)
                .sorted()
                .toList());
        System.out.println(words.stream().mapToInt(String::length).sum());
        System.out.println(words.stream().collect(Collectors.groupingBy(String::length)));
    }
}
