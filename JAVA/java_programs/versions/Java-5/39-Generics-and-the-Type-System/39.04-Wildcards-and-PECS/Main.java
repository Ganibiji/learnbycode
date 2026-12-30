import java.util.*;

public class Main {
    // Producer: extends. Consumer: super
    static double total(List<? extends Number> producer) {
        double sum = 0;
        for (Number n : producer) sum += n.doubleValue();     // safe to READ Number
        // producer.add(1);                                   // cannot add: exact type unknown
        return sum;
    }

    static void fill(List<? super Integer> consumer) {
        for (int i = 1; i <= 3; i++) consumer.add(i);         // safe to WRITE Integer
    }

    static <T> void copy(List<? extends T> from, List<? super T> to) {
        for (T item : from) to.add(item);
    }

    static int size(List<?> any) { return any.size(); }

    public static void main(String[] args) {
        System.out.println(total(List.of(1, 2)) + total(List.of(0.5)));
        List<Number> numbers = new ArrayList<>();
        fill(numbers);
        List<Object> objects = new ArrayList<>();
        copy(numbers, objects);
        System.out.println(numbers + " " + size(objects));
    }
}
