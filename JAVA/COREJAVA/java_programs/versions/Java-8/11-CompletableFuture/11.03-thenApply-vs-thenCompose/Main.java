import java.util.concurrent.CompletableFuture;

public class Main {
    // Two asynchronous lookups, the second depends on the first
    static CompletableFuture<String> findUser(int id) {
        return CompletableFuture.supplyAsync(() -> "user" + id);
    }

    static CompletableFuture<Integer> countOrders(String user) {
        return CompletableFuture.supplyAsync(() -> user.length());
    }

    public static void main(String[] args) {
        // thenApply: a plain synchronous transformation
        System.out.println(findUser(7).thenApply(String::toUpperCase).join());

        // thenApply with an async function gives a nested future
        CompletableFuture<CompletableFuture<Integer>> nested = findUser(7).thenApply(Main::countOrders);
        System.out.println(nested.join().join());

        // thenCompose flattens it
        CompletableFuture<Integer> flat = findUser(7).thenCompose(Main::countOrders);
        System.out.println(flat.join());

        findUser(1).thenAccept(u -> System.out.println("accepted " + u)).join();
    }
}
