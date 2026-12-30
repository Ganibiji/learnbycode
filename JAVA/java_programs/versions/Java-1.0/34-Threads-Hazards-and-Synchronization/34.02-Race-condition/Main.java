public class Main {
    static int unsafe = 0;
    static int safe = 0;
    static final Object LOCK = new Object();

    public static void main(String[] args) throws InterruptedException {
        Runnable work = () -> {
            for (int i = 0; i < 100_000; i++) {
                // Unprotected update versus protected update
                unsafe++;
                synchronized (LOCK) { safe++; }
            }
        };
        Thread a = new Thread(work), b = new Thread(work);
        a.start(); b.start();
        a.join(); b.join();
        System.out.println("unsafe = " + unsafe + " (often below 200000)");
        System.out.println("safe   = " + safe);
    }
}
