public class Main {
    public static void main(String[] args) throws InterruptedException {
        // A builder that names threads order-100, order-101, ...
        Thread.Builder builder = Thread.ofVirtual()
                .name("order-", 100)
                .uncaughtExceptionHandler((t, e) ->
                        System.out.println(t.getName() + " failed: " + e.getMessage()));

        Thread ok = builder.start(() -> System.out.println(Thread.currentThread().getName() + " ok"));
        ok.join();

        Thread bad = builder.start(() -> { throw new IllegalStateException("bad payload"); });
        bad.join();

        // Interrupt a sleeping virtual thread
        Thread sleeper = builder.start(() -> {
            try {
                Thread.sleep(10_000);
            } catch (InterruptedException e) {                 // interruption works as usual
                System.out.println(Thread.currentThread().getName() + " interrupted");
            }
        });
        sleeper.interrupt();
        sleeper.join();
    }
}
