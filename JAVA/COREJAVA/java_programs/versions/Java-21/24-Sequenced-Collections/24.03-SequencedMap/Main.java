import java.util.*;

public class Main {
    public static void main(String[] args) {
        SequencedMap<String, Integer> visits = new LinkedHashMap<>();
        visits.put("b", 2);
        visits.put("c", 3);
        // New methods to add at either end of a map
        visits.putFirst("a", 1);
        visits.putLast("b", 20);                    // updates and moves to the end

        System.out.println(visits);
        System.out.println(visits.firstEntry() + " " + visits.lastEntry());
        System.out.println(visits.reversed());
        System.out.println(visits.sequencedKeySet().reversed());
        System.out.println(visits.pollFirstEntry() + " left " + visits);

        SequencedMap<Integer, String> tree = new TreeMap<>(Map.of(2, "two", 1, "one"));
        System.out.println(tree.firstEntry().getValue() + " " + tree.lastEntry().getValue());
    }
}
