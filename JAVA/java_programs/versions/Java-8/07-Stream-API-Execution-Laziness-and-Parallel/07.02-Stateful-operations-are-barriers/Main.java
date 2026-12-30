import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        System.out.println("-- without sorted");
        // Each element goes through the whole pipeline before the next one
        Stream.of(3, 1, 2)
                .peek(n -> System.out.println("in  " + n))
                .forEach(n -> System.out.println("out " + n));

        System.out.println("-- with sorted");
        // sorted() must see every element before it passes any on
        Stream.of(3, 1, 2)
                .peek(n -> System.out.println("in  " + n))
                .sorted()
                .forEach(n -> System.out.println("out " + n));
    }
}
