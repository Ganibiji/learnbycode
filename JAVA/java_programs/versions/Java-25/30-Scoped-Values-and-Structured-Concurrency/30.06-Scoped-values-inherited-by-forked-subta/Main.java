import java.util.concurrent.StructuredTaskScope;

public class Main {
    static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();

    public static void main(String[] args) {
        ScopedValue.where(REQUEST_ID, "req-42").run(() -> {
            try (var scope = StructuredTaskScope.open()) {
                // Forked tasks inherit the scoped value
                var a = scope.fork(() -> "stock check [" + REQUEST_ID.get() + "]");
                var b = scope.fork(() -> "price check [" + REQUEST_ID.get() + "]");
                scope.join();
                System.out.println(a.get());
                System.out.println(b.get());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }
}
