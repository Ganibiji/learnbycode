import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> queue = new ArrayList<>();
        // Add at both ends
        queue.addLast("normal");
        queue.addFirst("urgent");       // O(n) on ArrayList, O(1) on ArrayDeque
        queue.addLast("later");
        System.out.println(queue);

        Deque<String> deque = new ArrayDeque<>(queue);
        deque.addFirst("critical");
        System.out.println(deque);

        try {
            List.of(1).addFirst(0);
        } catch (UnsupportedOperationException e) {
            System.out.println("immutable list cannot grow");
        }
    }
}
