import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("only"));
        System.out.println(list.getFirst() == list.getLast());
        System.out.println(list.removeLast());

        try {
            // The list is empty now
            list.getFirst();
        } catch (NoSuchElementException e) {
            System.out.println("empty list -> NoSuchElementException");
        }

        SequencedMap<String, String> empty = new LinkedHashMap<>();
        System.out.println(empty.firstEntry());     // map entry methods return null instead
    }
}
