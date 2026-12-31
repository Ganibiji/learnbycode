import java.util.List;
import java.util.function.*;

public class Main {
    // An ordinary static method
    static boolean isPalindromeCode(String code) {
        return new StringBuilder(code).reverse().toString().equals(code);
    }

    public static void main(String[] args) {
        // ClassName::staticMethod replaces x -> ClassName.staticMethod(x)
        Function<String, Integer> parse = Integer::parseInt;
        BinaryOperator<Integer> max = Math::max;
        Predicate<String> mirrored = Main::isPalindromeCode;       // your own static method

        System.out.println(parse.apply("123") + 1);
        System.out.println(max.apply(4, 11));
        System.out.println(List.of("abba", "abcd").stream().filter(mirrored).toList());
    }
}
