import java.lang.management.ManagementFactory;
import java.util.concurrent.CountDownLatch;

public class Main {
    static final Object A = new Object(), B = new Object();

    static Thread locker(Object first, Object second, CountDownLatch bothHoldOne) {
        Thread t = new Thread(() -> {
            // Each thread takes one lock, then waits for the other
            synchronized (first) {
                bothHoldOne.countDown();
                try { bothHoldOne.await(); } catch (InterruptedException ignored) { }
                synchronized (second) { }
            }
        });
        t.setDaemon(true);                          // so the JVM can still exit
        t.start();
        return t;
    }

    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(2);
        // Opposite lock order causes the deadlock
        locker(A, B, latch);
        locker(B, A, latch);
        Thread.sleep(300);

        long[] stuck = ManagementFactory.getThreadMXBean().findDeadlockedThreads();
        System.out.println("deadlocked threads: " + (stuck == null ? 0 : stuck.length));
        System.out.println("fix: every thread locks in the same order, or use tryLock with a timeout");
    }
}
