import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        // Primitive versions avoid wrapping values in objects
        IntPredicate even = n -> n % 2 == 0;                 // int -> boolean
        IntFunction<String> stars = n -> "*".repeat(n);      // int -> R
        ToIntFunction<String> length = String::length;       // T -> int
        IntUnaryOperator square = n -> n * n;                // int -> int
        IntBinaryOperator gcdStep = (a, b) -> a % b;         // (int,int) -> int
        IntSupplier answer = () -> 42;
        LongSupplier big = () -> 1L << 40;
        DoubleUnaryOperator half = d -> d / 2;
        ObjIntConsumer<StringBuilder> appendTimes = (sb, n) -> sb.append("#".repeat(n));

        // Each interface has its own method name
        System.out.println(even.test(8));
        System.out.println(stars.apply(3));
        System.out.println(length.applyAsInt("boxing"));
        System.out.println(square.andThen(square).applyAsInt(3));
        System.out.println(gcdStep.applyAsInt(17, 5));
        System.out.println(answer.getAsInt() + " " + big.getAsLong() + " " + half.applyAsDouble(9));
        StringBuilder sb = new StringBuilder();
        appendTimes.accept(sb, 4);
        System.out.println(sb);
    }
}
