import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Zed");
        names.add("Amy");
        names.add("Amy");
        System.out.println(names + " " + names.get(0));
        // Sort, then remove the first matching item
        Collections.sort(names);
        names.remove("Amy");
        System.out.println(names);
        List<Integer> fixed = List.of(1, 2, 3);   // cannot be changed
        System.out.println(fixed.contains(2));
    }
}
