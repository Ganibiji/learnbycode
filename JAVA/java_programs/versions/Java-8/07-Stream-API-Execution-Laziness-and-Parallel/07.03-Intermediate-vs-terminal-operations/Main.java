import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<String> effects = new ArrayList<>();

        // Building the pipeline does not run map
        Stream<Integer> built = Stream.of(1, 2, 3).map(n -> { effects.add("mapped " + n); return n; });
        System.out.println("after map:     " + effects);

        long howMany = built.count();
        // count() may skip map entirely when the size is already known (Java 9+)
        System.out.println("count = " + howMany + ", effects = " + effects);

        // forEach needs every element, so map runs
        Stream.of(1, 2, 3).map(n -> { effects.add("mapped " + n); return n; }).forEach(n -> {});
        System.out.println("after forEach: " + effects);
    }
}
