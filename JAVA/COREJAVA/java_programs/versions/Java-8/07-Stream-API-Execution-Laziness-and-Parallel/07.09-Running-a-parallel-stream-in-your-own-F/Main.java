import java.util.concurrent.ForkJoinPool;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("common pool parallelism = " + ForkJoinPool.commonPool().getParallelism());

        // Use a private pool instead of the shared common pool
        ForkJoinPool pool = new ForkJoinPool(3);
        try {
            String result = pool.submit(() -> IntStream.range(0, 100).parallel()
                    .mapToObj(i -> Thread.currentThread().getName().replaceAll("-worker-\\d+", ""))
                    .distinct()
                    .findFirst()
                    .orElse("?")).get();
            System.out.println("ran in " + result);
        } finally {
            pool.shutdown();
        }
    }
}
