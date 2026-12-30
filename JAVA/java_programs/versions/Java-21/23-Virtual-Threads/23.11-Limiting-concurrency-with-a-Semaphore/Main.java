import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        // At most 5 tasks may use the database at once
        Semaphore dbConnections = new Semaphore(5);
        AtomicInteger active = new AtomicInteger();
        AtomicInteger peak = new AtomicInteger();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 50; i++) {
                executor.submit(() -> {
                    dbConnections.acquire();
                    try {
                        peak.accumulateAndGet(active.incrementAndGet(), Math::max);
                        Thread.sleep(20);
                    } finally {
                        active.decrementAndGet();
                        dbConnections.release();
                    }
                    return null;
                });
            }
        }
        System.out.println("peak concurrent queries = " + peak.get());
    }
}
