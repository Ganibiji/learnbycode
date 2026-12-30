import java.util.concurrent.StructuredTaskScope;

public class Main {
    record Page(String user, int orders) {}

    static <T> T slow(T value) throws InterruptedException {
        Thread.sleep(100);
        return value;
    }

    public static void main(String[] args) throws InterruptedException {
        // Both subtasks belong to this block
        try (var scope = StructuredTaskScope.open()) {            // default: all succeed or fail
            var user = scope.fork(() -> slow("Asha"));
            var orders = scope.fork(() -> slow(3));
            scope.join();                                          // waits for both
            System.out.println(new Page(user.get(), orders.get()));
        }                                                          // no subtask survives this block
    }
}
