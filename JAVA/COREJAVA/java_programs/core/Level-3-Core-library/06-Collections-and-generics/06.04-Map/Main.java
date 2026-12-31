import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> stock = new LinkedHashMap<>();
        stock.put("pen", 10);
        stock.put("book", 5);
        stock.put("pen", 12);                       // replaces
        stock.merge("book", 1, Integer::sum);
        System.out.println(stock);
        System.out.println(stock.getOrDefault("bag", 0));
        // Loop over every key and value
        for (var e : stock.entrySet()) System.out.println(e.getKey() + " -> " + e.getValue());
    }
}
