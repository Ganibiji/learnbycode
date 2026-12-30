import java.util.*;

public class Main {
    public static void main(String[] args) {
        // A set that keeps insertion order
        SequencedSet<String> recent = new LinkedHashSet<>();
        recent.add("home");
        recent.add("cart");
        recent.add("pay");

        recent.addFirst("pay");          // moved to the front, no duplicate
        System.out.println(recent);
        recent.addLast("pay");
        System.out.println(recent);
        System.out.println(recent.reversed());

        SequencedSet<Integer> sorted = new TreeSet<>(List.of(3, 1));
        try {
            sorted.addFirst(0);          // position is decided by the comparator
        } catch (UnsupportedOperationException e) {
            System.out.println("sorted sets do not support addFirst");
        }
    }
}
