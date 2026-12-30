import java.util.function.IntBinaryOperator;

public class Main {
    // The switch returns a function
    static IntBinaryOperator operator(String symbol) {
        return switch (symbol) {
            case "+" -> Integer::sum;
            case "-" -> (a, b) -> a - b;
            case "*" -> (a, b) -> a * b;
            case "/" -> (a, b) -> {
                if (b == 0) throw new ArithmeticException("divide by zero");
                return a / b;
            };
            default -> throw new IllegalArgumentException("unknown operator " + symbol);
        };
    }

    public static void main(String[] args) {
        for (String s : new String[]{"+", "-", "*", "/"}) {
            System.out.println("12 " + s + " 4 = " + operator(s).applyAsInt(12, 4));
        }
        try {
            operator("%");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
