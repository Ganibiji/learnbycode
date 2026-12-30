import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    static void block() {
        try { Thread.sleep(20); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    // Compare blocking inside synchronized and inside ReentrantLock
    static long time(boolean useSynchronized) {
        long start = System.nanoTime();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 200; i++) {
                Object monitor = new Object();              // a separate lock per task:
                ReentrantLock lock = new ReentrantLock();   // no contention, only pinning
                executor.submit(() -> {
                    if (useSynchronized) {
                        synchronized (monitor) { block(); }
                    } else {
                        lock.lock();
                        try { block(); } finally { lock.unlock(); }
                    }
                });
            }
        }
        return (System.nanoTime() - start) / 1_000_000;
    }

    public static void main(String[] args) {
        System.out.println("Java " + Runtime.version().feature());
        System.out.println("synchronized:  " + time(true) + " ms");
        System.out.println("ReentrantLock: " + time(false) + " ms");
    }
}
