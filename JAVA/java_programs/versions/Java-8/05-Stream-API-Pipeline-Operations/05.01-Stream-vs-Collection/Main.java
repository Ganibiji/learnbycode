import java.util.*;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        // The source collection
        List<String> names = new ArrayList<>(List.of("asha", "bala"));

        Stream<String> pipeline = names.stream().map(String::toUpperCase);  // nothing runs yet
        names.add("chen");                          // added BEFORE the terminal operation

        System.out.println(pipeline.toList());      // includes CHEN
        System.out.println(names);                  // the source is not modified

        // A collection can be traversed again and again.
        for (String n : names) System.out.print(n + " ");
        for (String n : names) System.out.print(n + " ");
        System.out.println();
    }
}
