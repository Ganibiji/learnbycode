import java.util.concurrent.locks.*;

public class Main {
    static final ReentrantLock LOCK = new ReentrantLock();
    static final Condition TURN_CHANGED = LOCK.newCondition();
    static boolean pingTurn = true;

    static void play(String word, boolean isPing) {
        for (int i = 0; i < 3; i++) {
            LOCK.lock();
            try {
                // Wait until it is this thread's turn
                while (pingTurn != isPing) TURN_CHANGED.awaitUninterruptibly();
                System.out.println(word);
                pingTurn = !pingTurn;
                TURN_CHANGED.signalAll();
            } finally {
                LOCK.unlock();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread a = new Thread(() -> play("ping", true));
        Thread b = new Thread(() -> play("pong", false));
        b.start(); a.start();
        a.join(); b.join();
    }
}
