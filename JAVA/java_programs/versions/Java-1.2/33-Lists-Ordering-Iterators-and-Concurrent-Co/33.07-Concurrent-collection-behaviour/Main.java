import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        // NOT atomic: if (!map.containsKey(k)) map.put(k, v);
        System.out.println(map.putIfAbsent("k", 1));
        System.out.println(map.putIfAbsent("k", 2));
        map.compute("k", (key, v) -> v + 10);
        System.out.println(map);
        try {
            map.put("x", null);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap rejects null");
        }

        // Producer and consumer connected by a blocking queue
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);       // bounded: back-pressure
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) queue.put(i);
                queue.put(-1);                                            // poison pill
            } catch (InterruptedException ignored) { }
        });
        producer.start();
        int sum = 0;
        for (int v = queue.take(); v != -1; v = queue.take()) sum += v;
        producer.join();
        System.out.println("consumed sum " + sum);
    }
}
