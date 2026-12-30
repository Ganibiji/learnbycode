import java.util.*;

public class Main {
    static <T> String ends(SequencedCollection<T> c) {       // one method for every ordered type
        return c.getFirst() + " .. " + c.getLast();
    }

    public static void main(String[] args) {
        // Five collection types, same first and last methods
        System.out.println(ends(new ArrayList<>(List.of(1, 2, 3))));
        System.out.println(ends(new LinkedList<>(List.of("a", "b"))));
        System.out.println(ends(new ArrayDeque<>(List.of('x', 'y'))));
        System.out.println(ends(new LinkedHashSet<>(List.of(9, 8, 7))));
        System.out.println(ends(new TreeSet<>(List.of(5, 1, 3))));
    }
}
