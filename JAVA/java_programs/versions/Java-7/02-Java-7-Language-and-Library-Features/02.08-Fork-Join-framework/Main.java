import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class Main {
    static class Sum extends RecursiveTask<Long> {
        private final int from, to;
        Sum(int from, int to) { this.from = from; this.to = to; }

        @Override
        protected Long compute() {
            // Small range: add directly
            if (to - from <= 1000) {
                long total = 0;
                for (int i = from; i <= to; i++) total += i;
                return total;
            }
            // Large range: split into two halves
            int mid = (from + to) / 2;
            Sum left = new Sum(from, mid);
            left.fork();
            long right = new Sum(mid + 1, to).compute();
            return right + left.join();
        }
    }

    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();
        System.out.println(pool.invoke(new Sum(1, 100_000)));
        pool.shutdown();
    }
}
