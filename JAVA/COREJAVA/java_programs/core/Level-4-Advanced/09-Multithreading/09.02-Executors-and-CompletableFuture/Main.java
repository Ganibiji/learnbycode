import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // A pool with two threads
        ExecutorService pool = Executors.newFixedThreadPool(2);
        Future<Integer> future = pool.submit(() -> 6 * 7);
        System.out.println(future.get());
        // Run steps one after another in the background
        CompletableFuture.supplyAsync(() -> "java", pool)
                .thenApply(String::toUpperCase)
                .thenAccept(System.out::println)
                .join();
        pool.shutdown();
    }
}
