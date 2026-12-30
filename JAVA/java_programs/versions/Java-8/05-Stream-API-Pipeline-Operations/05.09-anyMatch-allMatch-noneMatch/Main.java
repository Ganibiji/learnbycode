import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        // Each match stops as soon as the answer is known
        System.out.println("any  " + trace().anyMatch(n -> n > 1));    // stops at 2
        System.out.println("all  " + trace().allMatch(n -> n < 2));    // stops at 2
        System.out.println("none " + trace().noneMatch(n -> n > 5));   // must see all

        // On an empty stream: any is false, all and none are true
        System.out.println("empty any  " + Stream.<Integer>empty().anyMatch(n -> true));
        System.out.println("empty all  " + Stream.<Integer>empty().allMatch(n -> false));  // vacuously true
        System.out.println("empty none " + Stream.<Integer>empty().noneMatch(n -> true));
    }

    // peek shows which elements were actually checked
    static Stream<Integer> trace() {
        return Stream.of(1, 2, 3).peek(n -> System.out.println("  checking " + n));
    }
}
