import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public class Main {
    // Calls again after a failure until no attempts are left
    static <T> CompletableFuture<T> retry(Supplier<CompletableFuture<T>> call, int attemptsLeft) {
        return call.get()
                .handle((value, error) -> {
                    if (error == null) return CompletableFuture.completedFuture(value);
                    if (attemptsLeft <= 1) return CompletableFuture.<T>failedFuture(error);
                    System.out.println("retrying, attempts left: " + (attemptsLeft - 1));
                    return retry(call, attemptsLeft - 1);
                })
                .thenCompose(f -> f);
    }

    public static void main(String[] args) {
        AtomicInteger calls = new AtomicInteger();
        // A task that fails twice, then succeeds
        Supplier<CompletableFuture<String>> flaky = () -> CompletableFuture.supplyAsync(() -> {
            if (calls.incrementAndGet() < 3) throw new IllegalStateException("temporary");
            return "payment accepted";
        });
        System.out.println(retry(flaky, 3).join());

        // Give up after a time limit
        String slow = new CompletableFuture<String>()                 // never completes
                .orTimeout(100, TimeUnit.MILLISECONDS)
                .exceptionally(e -> "timed out: " + (e instanceof TimeoutException))
                .join();
        System.out.println(slow);

        // Or use a default value after the time limit
        System.out.println(new CompletableFuture<String>()
                .completeOnTimeout("default quote", 100, TimeUnit.MILLISECONDS)
                .join());
    }
}
