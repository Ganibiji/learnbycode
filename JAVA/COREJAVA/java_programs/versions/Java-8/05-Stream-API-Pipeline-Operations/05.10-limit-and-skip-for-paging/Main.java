import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    // skip moves to the page, limit takes one page
    static <T> List<T> page(List<T> data, int pageNumber, int size) {
        return data.stream().skip((long) pageNumber * size).limit(size).toList();
    }

    public static void main(String[] args) {
        // Data: the numbers 1 to 11
        List<Integer> data = IntStream.rangeClosed(1, 11).boxed().toList();
        System.out.println(page(data, 0, 4));
        System.out.println(page(data, 2, 4));   // last, partial page
        System.out.println(page(data, 5, 4));   // beyond the end

        // The order of skip and limit changes the result
        System.out.println(Stream.iterate(1, n -> n + 1).limit(10).skip(7).toList());
        System.out.println(Stream.iterate(1, n -> n + 1).skip(7).limit(10).toList().size());
    }
}
