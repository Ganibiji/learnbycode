import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    record Txn(String account, int amount) {}

    public static void main(String[] args) {
        List<Txn> txns = List.of(new Txn("A", 100), new Txn("B", 50), new Txn("A", 25));

        // Without a merge function a repeated key is an error
        try {
            txns.stream().collect(Collectors.toMap(Txn::account, Txn::amount));
        } catch (IllegalStateException e) {
            System.out.println("Duplicate key without merge function");
        }

        // Merge: add the values
        var result1 = txns.stream().collect(Collectors.toMap(
                Txn::account, Txn::amount, Integer::sum, TreeMap::new));
        System.out.println(result1);

        // Merge: keep the latest
        var result2 = txns.stream().collect(Collectors.toMap(
                Txn::account, Txn::amount, (old, latest) -> latest, LinkedHashMap::new));
        System.out.println(result2);

        // Index by unique key
        Map<String, Integer> lengths = List.of("aa", "b").stream()
                .collect(Collectors.toMap(Function.identity(), String::length, (a, b) -> a, TreeMap::new));
        System.out.println(lengths);

        try {                                     // null values are rejected
            java.util.stream.Stream.of("k").collect(Collectors.toMap(k -> k, k -> null));
        } catch (NullPointerException e) {
            System.out.println("toMap does not accept null values");
        }
    }
}
