import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3));
        // reversed() is a live view, not a copy
        List<Integer> back = list.reversed();

        list.add(4);                     // visible through the view
        System.out.println(back);
        back.set(0, 40);                 // writes through to the original
        System.out.println(list);

        List<Integer> snapshot = new ArrayList<>(list.reversed());   // a copy
        list.clear();
        System.out.println(snapshot + " " + back);
    }
}
