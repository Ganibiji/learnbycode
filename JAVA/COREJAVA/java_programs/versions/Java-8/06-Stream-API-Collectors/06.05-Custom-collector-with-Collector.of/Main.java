import java.util.*;
import java.util.stream.Collector;
import java.util.stream.IntStream;

public class Main {
    static class Average {                      // the mutable container
        long sum, count;
        void add(int v) { sum += v; count++; }
        Average merge(Average other) { sum += other.sum; count += other.count; return this; }
        double result() { return count == 0 ? 0 : (double) sum / count; }
    }

    // A custom collector is built from four small functions
    static Collector<Integer, Average, Double> averaging() {
        return Collector.of(
                Average::new,          // supplier: a fresh container
                Average::add,          // accumulator: add one element
                Average::merge,        // combiner: join two partial containers
                Average::result,       // finisher: convert to the result
                Collector.Characteristics.UNORDERED);
    }

    // Cuts the stream into lists of a fixed size
    static <T> Collector<T, ?, List<List<T>>> batches(int size) {
        return Collector.of(
                () -> new ArrayList<List<T>>(),
                (all, item) -> {
                    if (all.isEmpty() || all.get(all.size() - 1).size() == size) all.add(new ArrayList<>());
                    all.get(all.size() - 1).add(item);
                },
                (a, b) -> { throw new UnsupportedOperationException("sequential only"); });
    }

    public static void main(String[] args) {
        // The same collector works sequentially and in parallel
        System.out.println(IntStream.rangeClosed(1, 100).boxed().collect(averaging()));
        System.out.println(IntStream.rangeClosed(1, 100).boxed().parallel().collect(averaging()));
        System.out.println(IntStream.rangeClosed(1, 7).boxed().collect(batches(3)));
    }
}
