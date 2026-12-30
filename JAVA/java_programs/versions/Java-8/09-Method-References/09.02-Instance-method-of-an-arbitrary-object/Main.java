import java.util.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        // The first argument becomes the object the method is called on
        Function<String, String> upper = String::toUpperCase;          // s -> s.toUpperCase()
        BiPredicate<String, String> startsWith = String::startsWith;   // (s, p) -> s.startsWith(p)
        Comparator<String> ignoreCase = String::compareToIgnoreCase;   // (a, b) -> a.compare...(b)

        System.out.println(upper.apply("ref"));
        System.out.println(startsWith.test("reference", "ref"));

        List<String> names = new ArrayList<>(List.of("bob", "Alice", "carl"));
        names.sort(ignoreCase);
        System.out.println(names);
    }
}
