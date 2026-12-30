import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.stream.LongStream;

public class Main {
    public static void main(String[] args) {
        long n = 20_000_000L;
        // Run the same sum sequentially, then in parallel
        for (boolean parallel : new boolean[]{false, true}) {
            Set<String> threads = new ConcurrentSkipListSet<>();
            LongStream numbers = LongStream.rangeClosed(1, n);
            if (parallel) numbers = numbers.parallel();

            // Time the calculation
            long start = System.nanoTime();
            long sum = numbers
                    .peek(x -> { if (x % 100_000 == 0) threads.add(Thread.currentThread().getName()); })
                    .sum();
            long ms = (System.nanoTime() - start) / 1_000_000;

            System.out.println((parallel ? "parallel  " : "sequential") + " sum=" + sum
                    + " threads=" + threads.size() + " time=" + ms + "ms");
        }
        System.out.println("cores = " + Runtime.getRuntime().availableProcessors());
    }
}
