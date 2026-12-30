import java.util.concurrent.atomic.*;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        AtomicInteger counter = new AtomicInteger();
        LongAdder adder = new LongAdder();
        // Count from many threads without locks
        IntStream.range(0, 10_000).parallel().forEach(i -> {
            counter.incrementAndGet();
            adder.increment();
        });
        System.out.println(counter.get() + " " + adder.sum());

        System.out.println(counter.compareAndSet(10_000, 1) + " " + counter.get());
        System.out.println(counter.compareAndSet(10_000, 2) + " " + counter.get());

        // The CAS retry loop that updateAndGet performs for you
        int current;
        do {
            current = counter.get();
        } while (!counter.compareAndSet(current, current * 50));
        System.out.println(counter.get());
        System.out.println(counter.updateAndGet(x -> x + 1));

        AtomicReference<String> state = new AtomicReference<>("IDLE");
        System.out.println(state.compareAndSet("IDLE", "RUNNING") + " " + state.get());
    }
}
