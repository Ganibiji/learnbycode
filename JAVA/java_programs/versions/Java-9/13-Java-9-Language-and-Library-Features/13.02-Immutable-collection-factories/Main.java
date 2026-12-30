import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Factory methods create unmodifiable collections
        List<String> list = List.of("a", "b", "c");
        Set<Integer> set = Set.of(1);
        Map<String, Integer> map = Map.of("x", 1);
        Map<String, Integer> big = Map.ofEntries(Map.entry("k1", 1), Map.entry("k2", 2));
        System.out.println(list + " " + set + " " + map + " " + new TreeMap<>(big));

        // Every one of these fails at run time
        attempt("add", () -> list.add("d"));
        attempt("set", () -> list.set(0, "z"));
        attempt("null element", () -> List.of("a", null));
        attempt("duplicate in Set.of", () -> Set.of(1, 1));
        attempt("duplicate key", () -> Map.of("k", 1, "k", 2));

        List<String> source = new ArrayList<>(List.of("p"));
        List<String> copy = List.copyOf(source);      // Java 10: a real snapshot
        List<String> view = Collections.unmodifiableList(source);
        source.add("q");
        System.out.println("copy " + copy + ", view " + view);
    }

    static void attempt(String what, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException e) {
            System.out.println(what + " -> " + e.getClass().getSimpleName());
        }
    }
}
