import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class Main {
    // A service call that can be made to fail
    static CompletableFuture<String> call(boolean fail) {
        return CompletableFuture.supplyAsync(() -> {
            if (fail) throw new IllegalStateException("service unavailable");
            return "live data";
        });
    }

    public static void main(String[] args) {
        // exceptionally runs only on failure
        System.out.println(call(false).exceptionally(ex -> "cached data").join());

        System.out.println(call(true).exceptionally(ex -> {
            // the failure arrives wrapped in CompletionException
            System.out.println(ex.getClass().getSimpleName() + " / " + ex.getCause().getMessage());
            return "cached data";
        }).join());

        try {
            call(true).join();
        } catch (CompletionException e) {
            System.out.println("join threw, cause: " + e.getCause().getClass().getSimpleName());
        }
    }
}
