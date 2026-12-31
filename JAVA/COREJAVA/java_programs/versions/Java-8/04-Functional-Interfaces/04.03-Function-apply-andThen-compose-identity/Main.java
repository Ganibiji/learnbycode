import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        // Two simple functions to combine
        Function<Integer, Integer> doubleIt = x -> x * 2;
        Function<Integer, Integer> addTen = x -> x + 10;

        System.out.println(doubleIt.apply(5));                  // 10
        System.out.println(doubleIt.andThen(addTen).apply(5));  // (5*2)+10
        System.out.println(doubleIt.compose(addTen).apply(5));  // (5+10)*2

        // The type may change along the chain.
        Function<String, Integer> length = String::length;
        Function<String, String> report = length.andThen(n -> "length=" + n);
        System.out.println(report.apply("pipeline"));

        // identity() is useful when an API wants a Function that changes nothing.
        System.out.println(Function.<String>identity().apply("same"));
    }
}
