import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        // Running balance
        System.out.println(Stream.of(100, -30, 50, -80)
                // scan emits every intermediate total
                .gather(Gatherers.scan(() -> 0, Integer::sum))
                .toList());

        // fold emits one value at the end and keeps encounter order
        System.out.println(Stream.of("a", "b", "c")
                .gather(Gatherers.fold(() -> "", (acc, s) -> s + acc))
                .findFirst().orElseThrow());

        // Works on infinite streams: scan is incremental
        System.out.println(Stream.iterate(1, n -> n + 1)
                .gather(Gatherers.scan(() -> 1L, (product, n) -> product * n))
                .limit(6)
                .toList());
    }
}
