import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Find the nearest keys
        NavigableMap<Integer, String> map = new TreeMap<>(Map.of(10, "low", 50, "high"));
        System.out.println(map.floorKey(30) + " " + map.ceilingKey(30));
        // A stack: last in, first out
        Deque<String> stack = new ArrayDeque<>();
        stack.push("a");
        stack.push("b");
        System.out.println(stack.pop());
        // Make a longer copy of an array
        System.out.println(Arrays.toString(Arrays.copyOf(new int[] {1, 2}, 3)));
    }
}
