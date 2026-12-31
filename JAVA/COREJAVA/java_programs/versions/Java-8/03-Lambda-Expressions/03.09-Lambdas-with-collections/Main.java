import java.util.*;

public class Main {
    public static void main(String[] args) {
        // A list with an empty entry and a duplicate
        List<String> cart = new ArrayList<>(List.of("pen", "book", "", "bag", "pen"));

        cart.removeIf(String::isEmpty);                 // delete matching elements
        cart.replaceAll(item -> item.toUpperCase());    // transform in place
        cart.forEach(item -> System.out.print(item + " "));
        System.out.println();

        // TreeMap keeps the keys sorted
        Map<String, Integer> quantity = new TreeMap<>();
        cart.forEach(item -> quantity.merge(item, 1, Integer::sum));   // count
        System.out.println(quantity);

        // Group the items by their length
        Map<Integer, List<String>> byLength = new TreeMap<>();
        cart.forEach(item -> byLength.computeIfAbsent(item.length(), k -> new ArrayList<>()).add(item));
        System.out.println(byLength);

        // Change every value, then drop the small ones
        quantity.replaceAll((item, count) -> count * 10);
        quantity.entrySet().removeIf(entry -> entry.getValue() < 20);
        System.out.println(quantity);
    }
}
