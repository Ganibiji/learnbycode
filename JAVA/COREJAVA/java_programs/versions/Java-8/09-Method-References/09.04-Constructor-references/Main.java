import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    record Point(int x, int y) {}

    public static void main(String[] args) {
        // ClassName::new refers to a constructor
        Supplier<List<String>> newList = ArrayList::new;                 // no-argument constructor
        Function<String, StringBuilder> fromText = StringBuilder::new;   // one argument
        BiFunction<Integer, Integer, Point> point = Point::new;          // two arguments

        System.out.println(newList.get());
        System.out.println(fromText.apply("abc").reverse());
        System.out.println(point.apply(2, 3));

        // Creates arrays of the right type
        String[] array = Stream.of("a", "b").toArray(String[]::new);     // array constructor
        System.out.println(array.length + " " + array.getClass().getSimpleName());

        TreeSet<Integer> sorted = Stream.of(3, 1, 2).collect(Collectors.toCollection(TreeSet::new));
        System.out.println(sorted);
    }
}
