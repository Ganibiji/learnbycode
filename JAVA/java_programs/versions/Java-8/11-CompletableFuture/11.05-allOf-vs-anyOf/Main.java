import java.util.List;
import java.util.concurrent.CompletableFuture;

public class Main {
    // A future that completes after a delay
    static CompletableFuture<String> after(int millis, String value) {
        return CompletableFuture.supplyAsync(() -> value,
                CompletableFuture.delayedExecutor(millis, java.util.concurrent.TimeUnit.MILLISECONDS));
    }

    public static void main(String[] args) {
        List<CompletableFuture<String>> parts = List.of(after(200, "A"), after(50, "B"), after(100, "C"));

        // allOf waits for every future
        List<String> all = CompletableFuture.allOf(parts.toArray(CompletableFuture[]::new))
                .thenApply(v -> parts.stream().map(CompletableFuture::join).toList())
                .join();
        System.out.println("allOf -> " + all);              // list order, not completion order

        // anyOf completes with the first one to finish
        Object fastest = CompletableFuture.anyOf(after(600, "slow mirror"), after(50, "fast mirror")).join();
        System.out.println("anyOf -> " + fastest);
    }
}
