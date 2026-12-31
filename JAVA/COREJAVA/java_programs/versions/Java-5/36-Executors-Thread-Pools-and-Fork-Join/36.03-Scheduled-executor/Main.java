import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
        ScheduledExecutorService timer = Executors.newSingleThreadScheduledExecutor();
        CountDownLatch three = new CountDownLatch(3);

        timer.schedule(() -> System.out.println("once, after 20 ms"), 20, TimeUnit.MILLISECONDS).get();

        // Repeat every 30 ms until cancelled
        ScheduledFuture<?> heartbeat = timer.scheduleAtFixedRate(() -> {
            if (three.getCount() > 0) {
                System.out.println("heartbeat " + (4 - three.getCount()));
                three.countDown();
            }
        }, 0, 30, TimeUnit.MILLISECONDS);

        three.await();
        heartbeat.cancel(false);
        timer.shutdown();
    }
}
