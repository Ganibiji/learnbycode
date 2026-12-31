import java.util.*;

public class Main {
    public static void main(String[] args) {
        String[] data = {"pear", "apple", "pear", "mango"};
        // The same data in different kinds of set
        System.out.println(new LinkedHashSet<>(Arrays.asList(data)));
        System.out.println(new TreeSet<>(Arrays.asList(data)));
        Set<String> set = new HashSet<>(Arrays.asList(data));
        System.out.println(set.size() + " " + set.add("apple"));
    }
}
