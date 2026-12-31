import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        AtomicInteger active = new AtomicInteger();
        AtomicInteger peak = new AtomicInteger();

        var results = Stream.of(1, 2, 3, 4, 5, 6, 7)
                // Run at most 3 slow calls at the same time
                .gather(Gatherers.mapConcurrent(3, id -> {
                    peak.accumulateAndGet(active.incrementAndGet(), Math::max);
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        throw new IllegalStateException(e);
                    }
                    active.decrementAndGet();
                    return "user-" + id;
                }))
                .toList();

        System.out.println(results);
        System.out.println("peak concurrency <= 3: " + (peak.get() <= 3));
    }
}
