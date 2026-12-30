import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        try {
            // submit returns a Future with the result
            Future<Integer> one = pool.submit(() -> 6 * 7);
            System.out.println(one.get());

            List<Callable<String>> tasks = List.of(() -> "a", () -> "b", () -> "c");
            for (Future<String> f : pool.invokeAll(tasks)) System.out.print(f.get());
            System.out.println();

            Future<?> failing = pool.submit(() -> { throw new IllegalStateException("boom"); });
            try {
                failing.get();                       // the exception surfaces only here
            } catch (ExecutionException e) {
                System.out.println("cause: " + e.getCause().getMessage());
            }
        } finally {
            pool.shutdown();                         // no new tasks, finish queued ones
            System.out.println(pool.awaitTermination(1, TimeUnit.SECONDS));
        }
    }
}
