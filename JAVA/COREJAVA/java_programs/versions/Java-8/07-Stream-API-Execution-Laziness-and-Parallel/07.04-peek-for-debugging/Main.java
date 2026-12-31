import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        // peek lets you watch elements pass each stage
        List<String> out = Stream.of("one", "two", "three", "four")
                .filter(s -> s.length() > 3)
                .peek(s -> System.out.println("kept:   " + s))
                .map(String::toUpperCase)
                .peek(s -> System.out.println("mapped: " + s))
                .toList();
        System.out.println(out);

        // The size is known, so peek does not run at all
        System.out.println(List.of(1, 2, 3).stream().peek(n -> System.out.println("never")).count());
    }
}
