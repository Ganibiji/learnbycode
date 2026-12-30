import java.util.List;
import java.util.function.*;

public class Main {
    // One generic pipeline: supply, filter, transform, consume
    static <T, R> int process(Supplier<List<T>> source, Predicate<T> filter,
                              Function<T, R> mapper, Consumer<R> sink) {
        int handled = 0;
        // Take each item from the source
        for (T item : source.get()) {
            if (filter.test(item)) {
                sink.accept(mapper.apply(item));
                handled++;
            }
        }
        return handled;
    }

    public static void main(String[] args) {
        // Plug in the four functions for a log alert job
        int count = process(
                () -> List.of("INFO start", "ERROR disk full", "INFO ping", "ERROR timeout"),
                line -> line.startsWith("ERROR"),
                line -> line.substring(6).toUpperCase(),
                msg -> System.out.println("ALERT: " + msg));

        System.out.println(count + " alerts raised");
    }
}
