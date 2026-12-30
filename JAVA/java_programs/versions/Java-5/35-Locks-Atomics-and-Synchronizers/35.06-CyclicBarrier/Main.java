import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger phase = new AtomicInteger();
        // All three threads wait here for each other
        CyclicBarrier barrier = new CyclicBarrier(3,
                () -> System.out.println("phase " + phase.incrementAndGet() + " complete"));

        Thread[] workers = new Thread[3];
        for (int i = 0; i < 3; i++) {
            workers[i] = new Thread(() -> {
                try {
                    barrier.await();          // end of phase 1
                    barrier.await();          // the same barrier is reused
                } catch (InterruptedException | BrokenBarrierException ignored) { }
            });
            workers[i].start();
        }
        for (Thread w : workers) w.join();
    }
}
