import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Runnable task = () -> System.out.println("hello from '" + Thread.currentThread().getName() + "'");

        // Four ways to start a virtual thread
        Thread.startVirtualThread(task).join();                 // 1. shortest
        Thread.ofVirtual().name("builder-thread").start(task).join();   // 2. builder

        ThreadFactory factory = Thread.ofVirtual().name("worker-", 1).factory();
        Thread a = factory.newThread(task);                     // 3. factory with numbering
        a.start(); a.join();
        Thread b = factory.newThread(task);
        b.start(); b.join();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {   // 4. executor
            Future<Boolean> f = executor.submit(() -> Thread.currentThread().isVirtual());
            System.out.println("executor uses virtual threads: " + f.get());
        }
    }
}
