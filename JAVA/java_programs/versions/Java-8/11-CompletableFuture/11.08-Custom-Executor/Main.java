import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        AtomicInteger id = new AtomicInteger();
        // A custom pool with named threads, for blocking work
        ExecutorService io = Executors.newFixedThreadPool(4, task -> {
            Thread t = new Thread(task, "io-" + id.incrementAndGet());
            t.setDaemon(true);
            return t;
        });

        try {
            String thread = CompletableFuture
                    .supplyAsync(() -> Thread.currentThread().getName(), io)
                    .join();
            System.out.println("supplyAsync ran on " + thread);

            // The Async variant runs this stage on the given pool
            CompletableFuture.completedFuture("x")
                    .thenApplyAsync(v -> Thread.currentThread().getName().startsWith("io-"), io)
                    .thenAccept(onIo -> System.out.println("thenApplyAsync on io pool: " + onIo))
                    .join();
        } finally {
            io.shutdown();
        }
    }
}
