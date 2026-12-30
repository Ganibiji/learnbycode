import java.util.ArrayList;
import java.util.List;

public class Main {
    // The list inside this record can still be changed
    record Leaky(List<String> tags) {}

    // Copying the list makes the record truly immutable
    record Safe(List<String> tags) {
        Safe { tags = List.copyOf(tags); }           // defensive, unmodifiable copy
    }

    public static void main(String[] args) {
        List<String> source = new ArrayList<>(List.of("a"));
        Leaky leaky = new Leaky(source);
        Safe safe = new Safe(source);

        source.add("b");
        leaky.tags().add("c");
        System.out.println("leaky " + leaky.tags());
        System.out.println("safe  " + safe.tags());

        try {
            safe.tags().add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("safe record cannot be modified");
        }
    }
}
