import java.util.*;
import java.util.function.Supplier;

public class Main {
    // A Supplier that remembers its first result
    static class Lazy<T> implements Supplier<T> {
        private Supplier<T> source;
        private T value;
        Lazy(Supplier<T> source) { this.source = source; }

        @Override
        public synchronized T get() {
            if (source != null) {            // compute once, then cache
                value = source.get();
                source = null;
            }
            return value;
        }
    }

    static void log(boolean debug, Supplier<String> message) {
        if (debug) System.out.println(message.get());   // built only when needed
    }

    public static void main(String[] args) {
        // The lambda does not run until get() is called
        Lazy<String> config = new Lazy<>(() -> {
            System.out.println("loading configuration...");
            return "timeout=30";
        });
        System.out.println("created, nothing loaded yet");
        System.out.println(config.get());
        System.out.println(config.get());

        // With debug off, the message is never built
        log(false, () -> { System.out.println("expensive!"); return "x"; });
        log(true, () -> "debug message");

        Supplier<List<String>> listFactory = ArrayList::new;
        System.out.println(listFactory.get() != listFactory.get());   // a new list each call
    }
}
