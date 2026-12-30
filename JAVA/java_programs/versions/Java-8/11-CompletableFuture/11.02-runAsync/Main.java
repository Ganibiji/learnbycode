import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        AtomicInteger sent = new AtomicInteger();

        // runAsync is for work that returns nothing
        CompletableFuture<Void> audit = CompletableFuture.runAsync(sent::incrementAndGet);

        // Run the next step after the task finishes
        audit.thenRun(() -> System.out.println("audit written, count = " + sent.get()))
             .join();
        System.out.println("result of a Void future: " + audit.join());
    }
}
