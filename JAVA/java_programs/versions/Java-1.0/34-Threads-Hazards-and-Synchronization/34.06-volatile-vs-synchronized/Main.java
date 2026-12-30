public class Main {
    static volatile boolean running = true;     // without volatile the loop may never stop
    static volatile int volatileCount = 0;

    public static void main(String[] args) throws InterruptedException {
        // A thread that loops until the flag changes
        Thread spinner = new Thread(() -> {
            long loops = 0;
            while (running) loops++;
            System.out.println("saw the stop flag");
        });
        spinner.start();
        Thread.sleep(50);
        running = false;                        // visible to the spinner
        spinner.join();

        // volatile does not make ++ atomic
        Runnable inc = () -> { for (int i = 0; i < 100_000; i++) volatileCount++; };
        Thread a = new Thread(inc), b = new Thread(inc);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("volatile count = " + volatileCount + " (updates are lost)");
    }
}
