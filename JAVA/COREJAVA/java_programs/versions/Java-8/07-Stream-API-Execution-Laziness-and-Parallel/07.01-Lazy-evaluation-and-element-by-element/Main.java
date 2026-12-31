import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        // Intermediate steps only describe the work
        Stream<String> pipeline = Stream.of("aa", "b", "ccc", "dddd")
                .filter(s -> { System.out.println("filter " + s); return s.length() > 1; })
                .map(s -> { System.out.println("  map  " + s); return s.toUpperCase(); });

        System.out.println("Pipeline built, nothing has run.");

        // The terminal step starts it, one element at a time
        String first = pipeline.filter(s -> s.length() == 3).findFirst().orElse("none");
        System.out.println("Result: " + first);        // "dddd" is never touched
    }
}
