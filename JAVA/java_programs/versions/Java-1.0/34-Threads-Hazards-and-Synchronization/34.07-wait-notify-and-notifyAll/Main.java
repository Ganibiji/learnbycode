import java.util.ArrayDeque;
import java.util.Queue;

public class Main {
    // A bounded buffer shared by producer and consumer
    static class Buffer {
        private final Queue<Integer> items = new ArrayDeque<>();

        synchronized void put(int v) throws InterruptedException {
            while (items.size() == 2) wait();      // releases the monitor while waiting
            items.add(v);
            notifyAll();                           // wake consumers
        }

        synchronized int take() throws InterruptedException {
            while (items.isEmpty()) wait();        // loop: spurious wake-ups are allowed
            int v = items.remove();
            notifyAll();
            return v;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Buffer buffer = new Buffer();
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) buffer.put(i);
            } catch (InterruptedException ignored) { }
        });
        producer.start();
        int sum = 0;
        for (int i = 0; i < 10; i++) sum += buffer.take();
        producer.join();
        System.out.println("sum = " + sum);
    }
}
