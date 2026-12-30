import java.util.*;

public class Main {
    // Generic methods declare their type before the return type
    static <T> void swap(T[] array, int i, int j) {
        T tmp = array[i]; array[i] = array[j]; array[j] = tmp;
    }

    static <T> Map<T, Integer> frequencies(Iterable<T> items) {
        Map<T, Integer> counts = new LinkedHashMap<>();
        for (T item : items) counts.merge(item, 1, Integer::sum);
        return counts;
    }

    public static void main(String[] args) {
        String[] words = {"a", "b", "c"};
        swap(words, 0, 2);
        System.out.println(Arrays.toString(words));
        System.out.println(frequencies(List.of("x", "y", "x")));
        System.out.println(Main.<Number>frequencies(List.of(1, 2.0, 1)));   // explicit type argument
    }
}
