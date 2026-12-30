import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class Main {
    public static void main(String[] args) {
        // A list of small text transformations
        List<UnaryOperator<String>> steps = List.of(
                String::strip,
                String::toLowerCase,
                s -> s.replaceAll("\\s+", "-"),
                s -> s.replaceAll("[^a-z0-9-]", ""));

        // Fold all steps into one function.
        Function<String, String> slugify = steps.stream()
                .map(op -> (Function<String, String>) op)
                .reduce(Function.identity(), Function::andThen);

        // Apply the combined function to sample text
        System.out.println(slugify.apply("  Java 8: Functional Interfaces!  "));
        System.out.println(slugify.apply("Stream   API"));
    }
}
