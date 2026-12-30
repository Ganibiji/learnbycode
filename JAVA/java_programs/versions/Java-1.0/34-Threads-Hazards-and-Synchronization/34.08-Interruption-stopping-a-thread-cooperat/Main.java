public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Interruption is a request that the thread must honour
        Thread worker = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("interrupted during sleep, flag=" + Thread.currentThread().isInterrupted());
                    Thread.currentThread().interrupt();      // restore the flag
                }
            }
            System.out.println("clean shutdown");
        });
        worker.start();
        Thread.sleep(50);
        worker.interrupt();
        worker.join();
    }
}
