import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Queue: first in, first out
        Queue<String> queue = new ArrayDeque<>(List.of("a", "b"));
        System.out.println(queue.poll() + " " + queue);
        // Stack: last in, first out
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);
        stack.push(2);
        System.out.println(stack.pop() + " " + stack.peek());
        var heap = new PriorityQueue<>(List.of(5, 1, 3));
        System.out.println(heap.poll());
        var nums = new ArrayList<>(List.of(1, 2, 3, 4));
        // Remove even numbers safely while looping
        for (var it = nums.iterator(); it.hasNext(); )
            if (it.next() % 2 == 0) it.remove();
        System.out.println(nums);
    }
}
