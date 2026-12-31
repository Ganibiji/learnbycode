import java.util.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        // Takes two inputs and returns one result
        BiFunction<Double, Integer, Double> lineTotal = (price, qty) -> price * qty;
        System.out.println(lineTotal.apply(49.5, 4));
        System.out.println(lineTotal.andThen(t -> "Rs " + t).apply(49.5, 4));

        BiConsumer<String, Integer> printStock = (item, n) -> System.out.println(item + ": " + n);
        Map<String, Integer> stock = new TreeMap<>(Map.of("apple", 5, "mango", 2));
        stock.forEach(printStock);                       // Map.forEach takes a BiConsumer

        // Replace a value based on the old one
        stock.compute("apple", (key, old) -> old - 1);   // BiFunction inside Map
        stock.computeIfPresent("mango", (key, old) -> old - 2 == 0 ? null : old - 2);
        System.out.println(stock);                       // returning null removes the entry

        // Returns whichever argument is larger
        BinaryOperator<Integer> longer = BinaryOperator.maxBy(Comparator.naturalOrder());
        System.out.println(longer.apply(3, 8));
    }
}
