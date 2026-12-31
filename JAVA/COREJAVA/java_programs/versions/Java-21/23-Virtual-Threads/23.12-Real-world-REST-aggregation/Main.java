import java.util.concurrent.*;

public class Main {
    record Dashboard(String profile, String balance, String offers) {}

    static String call(String result, int millis) throws InterruptedException {
        Thread.sleep(millis);
        return result;
    }

    // Wait up to 300 ms, otherwise use the fallback
    static String get(Future<String> future, String fallback) {
        try {
            return future.get(300, TimeUnit.MILLISECONDS);
        } catch (TimeoutException | ExecutionException e) {
            future.cancel(true);                      // interrupts the virtual thread
            return fallback;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return fallback;
        }
    }

    public static void main(String[] args) {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            // Three calls in parallel
            Future<String> profile = executor.submit(() -> call("Asha", 50));
            Future<String> balance = executor.submit(() -> call("12,500", 80));
            Future<String> offers  = executor.submit(() -> call("5% off", 5_000));   // too slow

            System.out.println(new Dashboard(
                    get(profile, "?"), get(balance, "?"), get(offers, "no offers")));
        }
    }
}
