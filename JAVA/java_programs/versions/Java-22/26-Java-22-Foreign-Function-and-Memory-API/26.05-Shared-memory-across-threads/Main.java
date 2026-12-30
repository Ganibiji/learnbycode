import java.lang.foreign.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // A confined arena belongs to one thread
        try (Arena confined = Arena.ofConfined()) {
            MemorySegment s = confined.allocate(ValueLayout.JAVA_INT);
            Thread t = new Thread(() -> {
                try {
                    s.set(ValueLayout.JAVA_INT, 0, 1);
                } catch (WrongThreadException e) {
                    System.out.println("confined: wrong thread");
                }
            });
            t.start(); t.join();
        }
        // A shared arena can be used by several threads
        try (Arena shared = Arena.ofShared()) {
            MemorySegment s = shared.allocate(ValueLayout.JAVA_INT);
            Thread t = new Thread(() -> s.set(ValueLayout.JAVA_INT, 0, 42));
            t.start(); t.join();
            System.out.println("shared: " + s.get(ValueLayout.JAVA_INT, 0));
        }
    }
}
