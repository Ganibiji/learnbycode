import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    static int count;
    static synchronized void increase() { count++; }

    public static void main(String[] args) throws InterruptedException {
        AtomicInteger atomic = new AtomicInteger();
        // Both threads increase both counters
        Runnable work = () -> {
            for (int i = 0; i < 10_000; i++) { increase(); atomic.incrementAndGet(); }
        };
        Thread a = new Thread(work), b = new Thread(work);
        // Start both, then wait for both
        a.start(); b.start();
        a.join(); b.join();
        System.out.println(count + " " + atomic.get());
    }
}
