import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        // Fixed windows do not overlap, sliding windows do
        System.out.println(IntStream.rangeClosed(1, 7).boxed()
                .gather(Gatherers.windowFixed(3)).toList());

        System.out.println(IntStream.rangeClosed(1, 5).boxed()
                .gather(Gatherers.windowSliding(3)).toList());

        // Moving average of prices
        System.out.println(Stream.of(10, 20, 60, 40)
                .gather(Gatherers.windowSliding(2))
                .map(w -> (w.get(0) + w.get(1)) / 2.0)
                .toList());
    }
}
