import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // One latch opens the gate, the other counts finished workers
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(3);
        AtomicInteger warmed = new AtomicInteger();

        for (String service : new String[]{"db", "cache", "queue"}) {
            new Thread(() -> {
                try {
                    start.await();
                    warmed.incrementAndGet();
                } catch (InterruptedException ignored) {
                } finally {
                    done.countDown();
                }
            }).start();
        }
        System.out.println("waiting at the gate: " + warmed.get());
        start.countDown();
        System.out.println("all ready: " + done.await(2, TimeUnit.SECONDS) + " count=" + warmed.get());
    }
}
