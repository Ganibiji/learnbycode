import java.util.List;
import java.util.concurrent.*;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) throws Exception {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            // Five tasks that each sleep, then return a square
            List<Callable<Integer>> tasks = IntStream.rangeClosed(1, 5)
                    .mapToObj(i -> (Callable<Integer>) () -> {
                        Thread.sleep(100);
                        return i * i;
                    })
                    .toList();

            int total = 0;
            // invokeAll waits for all of them
            for (Future<Integer> f : executor.invokeAll(tasks)) {
                total += f.resultNow();
            }
            System.out.println("sum of squares = " + total);

            // invokeAny returns the first success
            String first = executor.invokeAny(List.of(
                    () -> { Thread.sleep(500); return "slow replica"; },
                    () -> { Thread.sleep(50);  return "fast replica"; }));
            System.out.println(first);
        }
        System.out.println("all tasks finished");
    }
}
