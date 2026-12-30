import java.util.ArrayList;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
        try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {
            var tasks = new ArrayList<Future<Integer>>();
            // Start 1000 tasks, each on its own virtual thread
            for (int i = 0; i < 1000; i++) {
                tasks.add(pool.submit(() -> { Thread.sleep(100); return 1; }));
            }
            int done = 0;
            for (var task : tasks) done += task.get();
            System.out.println("Finished tasks: " + done);
            System.out.println("virtual: " + pool.submit(() -> Thread.currentThread().isVirtual()).get());
        }
    }
}
