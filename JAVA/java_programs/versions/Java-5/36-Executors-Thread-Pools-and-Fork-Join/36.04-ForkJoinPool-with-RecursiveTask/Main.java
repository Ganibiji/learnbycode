import java.util.concurrent.*;

public class Main {
    static class Sum extends RecursiveTask<Long> {
        private final long[] data; private final int from, to;
        Sum(long[] data, int from, int to) { this.data = data; this.from = from; this.to = to; }

        // Split the range until it is small, then add up
        @Override protected Long compute() {
            if (to - from <= 10_000) {                       // small enough: just loop
                long total = 0;
                for (int i = from; i < to; i++) total += data[i];
                return total;
            }
            int mid = (from + to) >>> 1;
            Sum left = new Sum(data, from, mid);
            left.fork();                                     // queue for another worker
            long right = new Sum(data, mid, to).compute();   // do the other half here
            return right + left.join();
        }
    }

    public static void main(String[] args) {
        long[] data = new long[1_000_000];
        for (int i = 0; i < data.length; i++) data[i] = i + 1;
        System.out.println(ForkJoinPool.commonPool().invoke(new Sum(data, 0, data.length)));
    }
}
