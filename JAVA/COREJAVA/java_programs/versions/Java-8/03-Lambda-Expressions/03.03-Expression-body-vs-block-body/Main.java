import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        // Expression body: a single expression, its value is returned.
        IntUnaryOperator square = n -> n * n;

        // Block body: statements, local variables, explicit return.
        IntUnaryOperator digitSum = n -> {
            int sum = 0;
            for (int rest = Math.abs(n); rest > 0; rest /= 10) {
                sum += rest % 10;
            }
            return sum;
        };

        // A statement expression is allowed for void interfaces.
        Consumer<String> print = s -> System.out.println("value: " + s);

        // Block body for a void interface needs no return.
        Consumer<String> framed = s -> {
            String line = "-".repeat(s.length());
            System.out.println(line);
            System.out.println(s);
            System.out.println(line);
        };

        // square gives the number, print shows it
        print.accept(String.valueOf(square.applyAsInt(12)));
        print.accept(String.valueOf(digitSum.applyAsInt(98765)));
        framed.accept("block body");
    }
}
