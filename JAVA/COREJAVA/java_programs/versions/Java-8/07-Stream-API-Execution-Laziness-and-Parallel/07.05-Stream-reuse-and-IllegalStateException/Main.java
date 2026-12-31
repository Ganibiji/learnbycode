import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        // A stream can be consumed only once
        Stream<String> stream = Stream.of("a", "b");
        stream.forEach(System.out::println);
        try {
            stream.count();                                  // second terminal operation
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        Stream<String> base = Stream.of("x");
        base.map(String::toUpperCase);                       // links a stage to 'base'
        try {
            base.filter(s -> true);                          // 'base' is already linked
        } catch (IllegalStateException e) {
            System.out.println("cannot branch a stream");
        }

        List<String> data = List.of("p", "q", "r");
        // Use a Supplier when you need the stream again
        Supplier<Stream<String>> fresh = data::stream;
        System.out.println(fresh.get().count() + " " + fresh.get().findFirst().get());
    }
}
