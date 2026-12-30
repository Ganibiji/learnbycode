import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        AtomicInteger completed = new AtomicInteger();
        long start = System.nanoTime();

        // Ten thousand blocking tasks, one virtual thread each
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.range(0, 10_000).forEach(i -> executor.submit(() -> {
                Thread.sleep(Duration.ofSeconds(1));       // stands for a database or HTTP call
                completed.incrementAndGet();
                return i;
            }));
        }

        System.out.println("completed = " + completed.get());
        System.out.println("elapsed ms = " + (System.nanoTime() - start) / 1_000_000);
    }
}
