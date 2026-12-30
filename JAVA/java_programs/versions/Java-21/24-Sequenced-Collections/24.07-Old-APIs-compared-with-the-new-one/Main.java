import java.util.*;

public class Main {
    public static void main(String[] args) {
        // The same data in three collection types
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3));
        SortedSet<Integer> sorted = new TreeSet<>(list);
        LinkedHashSet<Integer> linked = new LinkedHashSet<>(list);

        // Before Java 21: three different styles
        System.out.println(list.get(list.size() - 1));
        System.out.println(sorted.last());
        Integer last = null;
        for (Integer n : linked) last = n;                 // full traversal
        System.out.println(last);

        // Java 21: one style
        for (SequencedCollection<Integer> c : List.<SequencedCollection<Integer>>of(list, (TreeSet<Integer>) sorted, linked)) {
            System.out.print(c.getLast() + " ");
        }
        System.out.println();

        // Reverse iteration
        for (Integer n : linked.reversed()) System.out.print(n);
        System.out.println();
    }
}
