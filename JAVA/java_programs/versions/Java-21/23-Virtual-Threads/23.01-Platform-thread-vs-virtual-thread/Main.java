public class Main {
    public static void main(String[] args) throws InterruptedException {
        Runnable report = () -> {
            Thread t = Thread.currentThread();
            System.out.println("virtual=" + t.isVirtual() + " daemon=" + t.isDaemon());
        };

        // Start one thread of each kind and compare them
        Thread platform = Thread.ofPlatform().start(report);
        platform.join();

        Thread virtual = Thread.ofVirtual().start(report);
        virtual.join();

        // Virtual threads are always daemon threads with normal priority
        virtual = Thread.ofVirtual().unstarted(() -> {});
        System.out.println("state=" + virtual.getState() + " priority=" + virtual.getPriority());
        try {
            virtual.setDaemon(false);
        } catch (IllegalArgumentException e) {
            System.out.println("a virtual thread cannot be non-daemon");
        }
    }
}
