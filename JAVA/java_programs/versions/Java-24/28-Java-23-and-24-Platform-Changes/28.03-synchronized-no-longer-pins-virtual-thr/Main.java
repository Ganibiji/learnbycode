import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        long start = System.nanoTime();
        // Before Java 24 these tasks pinned their carrier threads
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 1000; i++) {
                Object monitor = new Object();
                executor.submit(() -> {
                    synchronized (monitor) {                 // blocking while holding a monitor
                        try { Thread.sleep(100); } catch (InterruptedException ignored) { }
                    }
                });
            }
        }
        System.out.println("1000 synchronized blocking tasks in "
                + (System.nanoTime() - start) / 1_000_000 + " ms on Java " + Runtime.version().feature());
    }
}
