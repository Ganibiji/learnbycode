import java.util.List;

public class Main {
    // Bounds limit which types are accepted
    static <T extends Number> double sum(List<T> numbers) {
        double total = 0;
        for (T n : numbers) total += n.doubleValue();
        return total;
    }

    // Recursive bound: T can be compared with T or with a supertype of T
    static <T extends Comparable<? super T>> T max(List<T> items) {
        T best = items.get(0);
        for (T item : items) if (item.compareTo(best) > 0) best = item;
        return best;
    }

    static <T extends Number & Comparable<T>> boolean isPositiveAndAbove(T value, T floor) {
        return value.doubleValue() > 0 && value.compareTo(floor) > 0;      // multiple bounds
    }

    public static void main(String[] args) {
        System.out.println(sum(List.of(1, 2, 3)));
        System.out.println(sum(List.of(1.5, 2.5)));
        System.out.println(max(List.of("pear", "apple", "zoo")));
        System.out.println(isPositiveAndAbove(10, 5));
    }
}
