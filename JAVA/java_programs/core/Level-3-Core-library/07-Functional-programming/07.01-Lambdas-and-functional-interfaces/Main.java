import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        Predicate<Integer> even = n -> n % 2 == 0;
        Function<String, Integer> length = String::length;   // method reference
        Consumer<String> print = System.out::println;
        Supplier<String> hello = () -> "hello";
        // Call each lambda through its method
        System.out.println(even.test(4) + " " + length.apply("java"));
        print.accept(hello.get());
    }
}
