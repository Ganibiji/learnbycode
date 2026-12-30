import java.util.List;
import java.util.concurrent.*;

public class Main {
    record Page(String user, List<String> orders, int points) {}

    // A fake API call that takes 200 ms
    static <T> CompletableFuture<T> api(T response, ExecutorService pool) {
        return CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(200); } catch (InterruptedException e) { throw new CompletionException(e); }
            return response;
        }, pool);
    }

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        try {
            long start = System.nanoTime();

            // Start three calls in parallel
            CompletableFuture<String> user = api("Asha", pool);
            CompletableFuture<List<String>> orders = api(List.of("O-1", "O-2"), pool);
            CompletableFuture<Integer> points = api(420, pool);

            // Build the page when all three are done
            Page page = CompletableFuture.allOf(user, orders, points)
                    .thenApply(v -> new Page(user.join(), orders.join(), points.join()))
                    .join();

            System.out.println(page);
            System.out.println("faster than sequential: " + ((System.nanoTime() - start) / 1_000_000 < 500));
        } finally {
            pool.shutdown();
        }
    }
}
