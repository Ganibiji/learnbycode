import java.util.*;
import java.util.concurrent.*;

public class Main {
    static void modifyWhileIterating(Collection<Integer> data) {
        String name = data.getClass().getSimpleName();
        try {
            int added = 0;
            for (Integer n : data) {
                // Change the collection while looping over it
                if (added++ == 0) data.add(100);
            }
            System.out.println(name + ": ok, now " + data);
        } catch (ConcurrentModificationException e) {
            System.out.println(name + ": ConcurrentModificationException");
        }
    }

    public static void main(String[] args) {
        modifyWhileIterating(new ArrayList<>(List.of(1, 2, 3)));        // fail-fast
        modifyWhileIterating(new CopyOnWriteArrayList<>(List.of(1, 2))); // snapshot iterator
        modifyWhileIterating(new ConcurrentSkipListSet<>(List.of(1, 2))); // weakly consistent

        // Correct way to delete during iteration
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4));
        for (Iterator<Integer> it = list.iterator(); it.hasNext(); ) {
            if (it.next() % 2 == 0) it.remove();
        }
        System.out.println(list);
    }
}
