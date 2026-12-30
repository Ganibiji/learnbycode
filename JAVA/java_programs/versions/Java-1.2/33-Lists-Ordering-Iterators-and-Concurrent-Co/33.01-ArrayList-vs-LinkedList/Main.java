import java.util.*;

public class Main {
    static long time(Runnable r) {
        long start = System.nanoTime();
        r.run();
        return (System.nanoTime() - start) / 1_000_000;
    }

    public static void main(String[] args) {
        for (List<Integer> list : List.of(new ArrayList<Integer>(), new LinkedList<Integer>())) {
            String name = list.getClass().getSimpleName();
            // Fill the list, then time three operations
            for (int i = 0; i < 100_000; i++) list.add(i);

            long indexed = time(() -> {
                long sum = 0;
                for (int i = 0; i < list.size(); i += 10) sum += list.get(i);
            });
            long iterate = time(() -> { long sum = 0; for (int v : list) sum += v; });
            long front = time(() -> { for (int i = 0; i < 5_000; i++) list.add(0, i); });

            System.out.println(name + " get(i)=" + indexed + "ms iterate=" + iterate + "ms addFirst=" + front + "ms");
        }
    }
}
