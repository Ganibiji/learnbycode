import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    static void run(boolean fair) throws InterruptedException {
        ReentrantLock lock = new ReentrantLock(fair);
        AtomicBoolean running = new AtomicBoolean(true);
        int[] turns = new int[4];
        Thread[] threads = new Thread[4];
        for (int i = 0; i < 4; i++) {
            int id = i;
            // Count how often each thread gets the lock
            threads[i] = new Thread(() -> {
                while (running.get()) {
                    lock.lock();
                    try { turns[id]++; } finally { lock.unlock(); }
                }
            });
            threads[i].start();
        }
        Thread.sleep(200);
        running.set(false);
        for (Thread t : threads) t.join();
        System.out.println((fair ? "fair   " : "unfair ") + Arrays.toString(turns));
    }

    public static void main(String[] args) throws InterruptedException {
        run(false);
        run(true);
    }
}
