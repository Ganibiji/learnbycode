import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<String> input = java.util.Arrays.asList("a", " ", null, "b", "");

        // Predicate.not reads better than a negating lambda
        System.out.println(input.stream()
                .filter(Objects::nonNull)
                .filter(Predicate.not(String::isBlank))    // no lambda needed to negate
                .toList());

        System.out.println(input.stream()
                .filter(Predicate.not(Objects::isNull))
                .count());
    }
}
