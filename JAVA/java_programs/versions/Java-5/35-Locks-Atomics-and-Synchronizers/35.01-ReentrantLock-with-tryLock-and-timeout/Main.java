import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    static final ReentrantLock LOCK = new ReentrantLock();

    static void attempt(String who) {
        try {
            // Wait only a limited time for the lock
            if (LOCK.tryLock(100, TimeUnit.MILLISECONDS)) {
                try { System.out.println(who + " got the lock"); }
                finally { LOCK.unlock(); }                       // always in finally
            } else {
                System.out.println(who + " gave up");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        LOCK.lock();
        try {
            Thread other = new Thread(() -> attempt("worker"));
            other.start();
            other.join();
            System.out.println("hold count " + LOCK.getHoldCount());
        } finally {
            LOCK.unlock();
        }
        attempt("main");
    }
}
