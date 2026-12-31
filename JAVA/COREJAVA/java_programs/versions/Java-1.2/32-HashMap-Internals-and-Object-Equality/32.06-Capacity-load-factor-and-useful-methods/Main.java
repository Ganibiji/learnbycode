import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> sized = HashMap.newHashMap(1000);     // Java 19: no resize for 1000 entries
        sized.put("x", 1);

        Map<String, Integer> stock = new HashMap<>();
        // Methods that replace "check, then put" code
        stock.putIfAbsent("pen", 10);
        stock.putIfAbsent("pen", 99);
        stock.merge("pen", 5, Integer::sum);
        stock.computeIfAbsent("ink", k -> 3);
        stock.computeIfPresent("ink", (k, v) -> v - 3 == 0 ? null : v - 3);
        System.out.println(stock);
        System.out.println(stock.getOrDefault("ink", 0));

        stock.put(null, 1);                                        // one null key, in bucket 0
        stock.put("n", null);
        System.out.println(stock.containsKey("n") + " " + stock.get("n") + " " + stock.get(null));
    }
}
