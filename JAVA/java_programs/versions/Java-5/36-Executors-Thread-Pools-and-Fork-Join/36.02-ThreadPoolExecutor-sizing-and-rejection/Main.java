import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch release = new CountDownLatch(1);
        // One core thread, two maximum, a queue of one
        ThreadPoolExecutor pool = new ThreadPoolExecutor(
                1, 2, 30, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(1),
                new ThreadPoolExecutor.AbortPolicy());

        Runnable blocked = () -> {
            try { release.await(); } catch (InterruptedException ignored) { }
        };
        // Four tasks: run, queue, extra thread, reject
        for (int i = 1; i <= 4; i++) {
            try {
                pool.execute(blocked);
                System.out.println("task " + i + " accepted, threads=" + pool.getPoolSize()
                        + " queued=" + pool.getQueue().size());
            } catch (RejectedExecutionException e) {
                System.out.println("task " + i + " rejected");
            }
        }
        release.countDown();
        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.SECONDS);
        System.out.println("completed " + pool.getCompletedTaskCount());
    }
}
