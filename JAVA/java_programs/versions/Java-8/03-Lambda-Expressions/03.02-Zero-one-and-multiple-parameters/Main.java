import java.util.function.*;

public class Main {
    // A custom interface with one method, so a lambda can implement it
    @FunctionalInterface
    interface TriFunction<A, B, C, R> { R apply(A a, B b, C c); }   // the JDK has no 3-argument form

    public static void main(String[] args) {
        // No parameters: empty parentheses are required
        Supplier<String> none = () -> "no parameters";
        Function<String, Integer> one = text -> text.length();                  // no parentheses
        BiFunction<Integer, Integer, Integer> two = (a, b) -> a + b;            // parentheses required
        TriFunction<Integer, Integer, Integer, Integer> three = (a, b, c) -> a * b + c;
        BinaryOperator<Integer> typed = (Integer a, Integer b) -> Math.max(a, b); // explicit types

        // Call each lambda through its interface method
        System.out.println(none.get());
        System.out.println(one.apply("lambda"));
        System.out.println(two.apply(2, 3));
        System.out.println(three.apply(2, 3, 4));
        System.out.println(typed.apply(7, 9));
    }
}
