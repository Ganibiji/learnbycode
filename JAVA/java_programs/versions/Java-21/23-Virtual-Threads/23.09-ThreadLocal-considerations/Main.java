import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    static final AtomicInteger CREATED = new AtomicInteger();
    // Counts how many buffers get created
    static final ThreadLocal<StringBuilder> BUFFER = ThreadLocal.withInitial(() -> {
        CREATED.incrementAndGet();
        return new StringBuilder(4096);
    });

    static int createdWith(java.util.concurrent.ExecutorService executor) {
        CREATED.set(0);
        try (executor) {
            for (int i = 0; i < 1000; i++) {
                executor.submit(() -> BUFFER.get().append('x'));
            }
        }
        return CREATED.get();
    }

    public static void main(String[] args) {
        // With virtual threads a ThreadLocal is not reused
        System.out.println("pool of 4:  " + createdWith(Executors.newFixedThreadPool(4)) + " buffers");
        System.out.println("virtual:    " + createdWith(Executors.newVirtualThreadPerTaskExecutor()) + " buffers");
        // For request context, see ScopedValue (final in Java 25).
    }
}
