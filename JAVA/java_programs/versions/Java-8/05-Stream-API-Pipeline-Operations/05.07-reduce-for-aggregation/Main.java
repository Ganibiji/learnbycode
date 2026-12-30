import java.util.List;
import java.util.stream.Stream;

public class Main {
    record Item(String name, int qty, double price) {}

    public static void main(String[] args) {
        // Sample numbers
        List<Integer> numbers = List.of(3, 8, 2);

        // 1. No identity: the result is Optional because the stream may be empty
        System.out.println(numbers.stream().reduce(Integer::max));
        System.out.println(Stream.<Integer>empty().reduce(Integer::max));

        // 2. Identity: identity op x must equal x
        System.out.println(numbers.stream().reduce(0, Integer::sum));
        System.out.println(numbers.stream().reduce(1, (a, b) -> a * b));

        // 3. Identity + accumulator + combiner: result type differs from element type
        List<Item> cart = List.of(new Item("pen", 2, 10.0), new Item("bag", 1, 499.0));
        double total = cart.stream().reduce(0.0,
                (sum, item) -> sum + item.qty() * item.price(),
                Double::sum);                              // used only to merge parallel parts
        System.out.println(total);

        // Usually clearer: a primitive stream
        System.out.println(cart.stream().mapToDouble(i -> i.qty() * i.price()).sum());
        System.out.println(cart.stream().mapToInt(Item::qty).summaryStatistics().getMax());
    }
}
