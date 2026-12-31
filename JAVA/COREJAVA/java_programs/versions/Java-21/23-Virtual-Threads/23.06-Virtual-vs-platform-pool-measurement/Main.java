import java.util.concurrent.*;

public class Main {
    // Times many tasks that only wait
    static long run(ExecutorService executor, int tasks) {
        long start = System.nanoTime();
        try (executor) {
            for (int i = 0; i < tasks; i++) {
                executor.submit(() -> { Thread.sleep(50); return null; });
            }
        }
        return (System.nanoTime() - start) / 1_000_000;
    }

    // Times tasks that only compute
    static long cpu(ExecutorService executor) {
        long start = System.nanoTime();
        try (executor) {
            for (int i = 0; i < 64; i++) {
                executor.submit(() -> {
                    long x = 0;
                    for (int j = 0; j < 5_000_000; j++) x += j % 7;
                    return x;
                });
            }
        }
        return (System.nanoTime() - start) / 1_000_000;
    }

    public static void main(String[] args) {
        int cores = Runtime.getRuntime().availableProcessors();
        // Virtual threads help waiting work, not CPU work
        System.out.println("I/O  fixed(100): " + run(Executors.newFixedThreadPool(100), 2000) + " ms");
        System.out.println("I/O  virtual:    " + run(Executors.newVirtualThreadPerTaskExecutor(), 2000) + " ms");
        System.out.println("CPU  fixed(" + cores + "): " + cpu(Executors.newFixedThreadPool(cores)) + " ms");
        System.out.println("CPU  virtual:    " + cpu(Executors.newVirtualThreadPerTaskExecutor()) + " ms");
    }
}
