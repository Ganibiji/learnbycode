import java.util.concurrent.CompletableFuture;

public class Main {
    public static void main(String[] args) {
        // Runs the task on a background thread and returns at once
        CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() -> {
            System.out.println("computing on " + Thread.currentThread().getName());
            return 250;
        });

        System.out.println("main continues");
        // join() waits for the result
        System.out.println("price = " + price.join());     // join() = get() with unchecked exceptions
        System.out.println("done? " + price.isDone());
    }
}
