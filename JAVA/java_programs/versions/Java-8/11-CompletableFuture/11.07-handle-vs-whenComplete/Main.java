import java.util.concurrent.CompletableFuture;

public class Main {
    public static void main(String[] args) {
        // handle sees both outcomes and can replace the result
        String recovered = CompletableFuture.<String>failedFuture(new IllegalStateException("x"))
                .handle((value, error) -> error == null ? value : "recovered")
                .join();
        System.out.println(recovered);

        // whenComplete only observes, the result passes through
        String observed = CompletableFuture.completedFuture("ok")
                .whenComplete((value, error) -> System.out.println("log: value=" + value + " error=" + error))
                .join();
        System.out.println(observed);

        CompletableFuture.<String>failedFuture(new IllegalStateException("y"))
                .whenComplete((v, e) -> System.out.println("log failure: " + e.getMessage()))
                .exceptionally(e -> {
                    System.out.println("still failed downstream");
                    return null;
                })
                .join();
    }
}
