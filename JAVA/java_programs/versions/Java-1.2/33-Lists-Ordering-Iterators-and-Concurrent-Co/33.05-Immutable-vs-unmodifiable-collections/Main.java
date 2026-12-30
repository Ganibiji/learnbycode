import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> source = new ArrayList<>(List.of("a"));
        List<String> view = Collections.unmodifiableList(source);   // a window onto source
        List<String> copy = List.copyOf(source);                    // independent

        source.add("b");
        // The view follows the source, the copy does not
        System.out.println("view " + view + " copy " + copy);

        List<StringBuilder> shallow = List.of(new StringBuilder("x"));
        shallow.get(0).append('!');                                 // elements can still change
        System.out.println(shallow);

        try {
            view.add("c");
        } catch (UnsupportedOperationException e) {
            System.out.println("view rejects writes");
        }
    }
}
