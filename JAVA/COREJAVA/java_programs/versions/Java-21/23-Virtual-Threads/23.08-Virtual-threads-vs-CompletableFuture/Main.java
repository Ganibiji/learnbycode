import java.util.concurrent.*;

public class Main {
    // Two slow steps, the second needs the first
    static String user() { sleep(); return "Asha"; }
    static int orders(String user) { sleep(); return user.length(); }
    static void sleep() {
        try { Thread.sleep(100); } catch (InterruptedException e) { throw new IllegalStateException(e); }
    }

    public static void main(String[] args) throws Exception {
        // Style 1: CompletableFuture composition
        String a = CompletableFuture.supplyAsync(Main::user)
                .thenCompose(u -> CompletableFuture.supplyAsync(() -> u + " has " + orders(u) + " orders"))
                .exceptionally(e -> "failed")
                .join();
        System.out.println(a);

        // Style 2: blocking code, ordinary try/catch and stack traces
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<String> b = executor.submit(() -> {
                String u = user();
                return u + " has " + orders(u) + " orders";
            });
            System.out.println(b.get());
        }
    }
}
