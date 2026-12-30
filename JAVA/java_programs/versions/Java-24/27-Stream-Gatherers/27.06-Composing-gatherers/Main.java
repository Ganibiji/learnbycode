import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        // Two gatherers joined into one
        var runningPairs = Gatherers.<Integer, Integer>scan(() -> 0, Integer::sum)
                .andThen(Gatherers.windowFixed(2));

        System.out.println(Stream.of(1, 2, 3, 4, 5).gather(runningPairs).toList());
    }
}
