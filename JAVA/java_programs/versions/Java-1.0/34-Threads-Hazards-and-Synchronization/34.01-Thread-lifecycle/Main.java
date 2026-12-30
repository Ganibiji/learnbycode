public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Walk one thread through every thread state
        Object lock = new Object();
        Thread t = new Thread(() -> {
            synchronized (lock) {                   // BLOCKED while main holds the lock
                try {
                    lock.wait();                    // WAITING
                    Thread.sleep(200);              // TIMED_WAITING
                } catch (InterruptedException ignored) { }
            }
        });
        System.out.println(t.getState());

        synchronized (lock) {
            t.start();
            while (t.getState() != Thread.State.BLOCKED) Thread.onSpinWait();
            System.out.println(t.getState());
        }
        while (t.getState() != Thread.State.WAITING) Thread.onSpinWait();
        System.out.println(t.getState());

        synchronized (lock) { lock.notify(); }
        while (t.getState() != Thread.State.TIMED_WAITING) Thread.onSpinWait();
        System.out.println(t.getState());

        t.join();
        System.out.println(t.getState());
    }
}
