import java.util.List;
import java.util.concurrent.*;

public class Main {
    // The standard two-step shutdown
    static void shutdown(ExecutorService pool) {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(200, TimeUnit.MILLISECONDS)) {
                List<Runnable> never = pool.shutdownNow();      // interrupts running tasks
                System.out.println("forcing, never started: " + never.size());
                pool.awaitTermination(1, TimeUnit.SECONDS);
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        ExecutorService pool = Executors.newSingleThreadExecutor();
        pool.submit(() -> {
            try { Thread.sleep(5_000); }
            catch (InterruptedException e) { System.out.println("long task interrupted"); }
        });
        pool.submit(() -> System.out.println("queued"));
        shutdown(pool);
        System.out.println("terminated " + pool.isTerminated());
    }
}
