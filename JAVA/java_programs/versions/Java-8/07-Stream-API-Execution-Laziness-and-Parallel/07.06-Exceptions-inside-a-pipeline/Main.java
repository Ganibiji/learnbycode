import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Main {
    // Turns a parsing failure into an empty Optional
    static Optional<Integer> parse(String s) {
        try {
            return Optional.of(Integer.parseInt(s));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    public static void main(String[] args) {
        List<String> raw = List.of("10", "x", "30");

        // One bad value stops the whole pipeline
        try {
            raw.stream().map(Integer::parseInt).forEach(n -> System.out.println("parsed " + n));
        } catch (NumberFormatException e) {
            System.out.println("pipeline aborted: " + e.getMessage());
        }

        // Skip bad rows
        System.out.println(raw.stream().map(Main::parse).flatMap(Optional::stream).toList());

        // Or keep both outcomes
        System.out.println(raw.stream()
                .map(s -> parse(s).map(n -> "ok:" + n).orElse("bad:" + s))
                .toList());

        // onClose + try-with-resources runs cleanup even after a failure
        try (Stream<String> s = raw.stream().onClose(() -> System.out.println("closed"))) {
            s.map(Integer::parseInt).toList();
        } catch (NumberFormatException e) {
            System.out.println("failed after close");
        }
    }
}
