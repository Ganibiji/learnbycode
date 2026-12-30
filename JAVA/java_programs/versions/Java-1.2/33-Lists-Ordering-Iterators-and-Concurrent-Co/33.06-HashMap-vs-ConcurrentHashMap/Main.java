import java.util.*;
import java.util.concurrent.*;

public class Main {
    static int count(Map<String, Integer> map) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        // The same concurrent updates on two kinds of map
        for (int i = 0; i < 100_000; i++) {
            pool.submit(() -> map.merge("hits", 1, Integer::sum));
        }
        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.MINUTES);
        return map.get("hits");
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("HashMap:           " + count(new HashMap<>()) + " (usually less than 100000)");
        System.out.println("ConcurrentHashMap: " + count(new ConcurrentHashMap<>()));
    }
}
