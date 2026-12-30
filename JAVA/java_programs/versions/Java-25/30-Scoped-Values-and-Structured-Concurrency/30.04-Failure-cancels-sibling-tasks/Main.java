import java.util.concurrent.StructuredTaskScope;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        try (var scope = StructuredTaskScope.open()) {
            var slow = scope.fork(() -> {
                Thread.sleep(5_000);
                return "report";
            });
            // One failure cancels the other task
            scope.fork(() -> {
                Thread.sleep(50);
                throw new IllegalStateException("payment service down");
            });
            try {
                scope.join();
            } catch (StructuredTaskScope.FailedException e) {
                System.out.println("failed: " + e.getCause().getMessage());
                System.out.println("sibling state: " + slow.state());   // cancelled, never completed
            }
        }
    }
}
