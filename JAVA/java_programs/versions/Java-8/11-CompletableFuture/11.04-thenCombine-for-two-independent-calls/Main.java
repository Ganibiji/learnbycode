import java.util.concurrent.CompletableFuture;

public class Main {
    // Simulates a slow remote call
    static <T> CompletableFuture<T> remote(T value, int millis) {
        return CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(millis); } catch (InterruptedException e) { throw new IllegalStateException(e); }
            return value;
        });
    }

    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        // Start both calls, then combine the two results
        String invoice = remote(1000.0, 300)
                .thenCombine(remote(0.18, 300), (amount, tax) -> "total " + (amount + amount * tax))
                .join();

        long elapsed = System.currentTimeMillis() - start;
        System.out.println(invoice);
        System.out.println("ran concurrently: " + (elapsed < 550));   // not 600 ms
    }
}
