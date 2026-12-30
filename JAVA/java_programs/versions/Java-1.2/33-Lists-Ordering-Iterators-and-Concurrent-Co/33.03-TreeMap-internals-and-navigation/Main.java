import java.util.*;

public class Main {
    public static void main(String[] args) {
        NavigableMap<Integer, String> slabs = new TreeMap<>();
        slabs.put(500_000, "5%");
        slabs.put(0, "nil");
        slabs.put(1_000_000, "20%");

        System.out.println(slabs);
        // TreeMap can find neighbouring keys
        System.out.println(slabs.floorEntry(750_000).getValue());      // largest key <= argument
        System.out.println(slabs.ceilingKey(600_000));
        System.out.println(slabs.headMap(500_000, true));
        System.out.println(slabs.descendingMap().firstKey());

        // Equality is decided by compare(), not equals()
        Set<String> ignoreCase = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        ignoreCase.add("Java");
        ignoreCase.add("JAVA");
        System.out.println(ignoreCase);
    }
}
