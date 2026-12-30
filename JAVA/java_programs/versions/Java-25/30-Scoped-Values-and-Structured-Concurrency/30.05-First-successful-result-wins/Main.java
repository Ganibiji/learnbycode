import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.Joiner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Take the first successful answer
        try (var scope = StructuredTaskScope.open(Joiner.<String>anySuccessfulResultOrThrow())) {
            scope.fork(() -> { Thread.sleep(2_000); return "mirror A"; });
            scope.fork(() -> { Thread.sleep(50);    return "mirror B"; });
            scope.fork(() -> { throw new IllegalStateException("mirror C is down"); });
            System.out.println(scope.join());
        }
    }
}
