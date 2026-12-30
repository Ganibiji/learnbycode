import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        // Only 2 requests are allowed at a time
        Semaphore permits = new Semaphore(2);
        for (int request = 1; request <= 4; request++) {
            boolean admitted = permits.tryAcquire();
            System.out.println("request " + request + (admitted ? " admitted" : " rejected (HTTP 429)"));
        }
        permits.release();
        System.out.println("after release, available = " + permits.availablePermits());
    }
}
