import java.util.*;

public class Main {
    static class Publisher {
        final List<Runnable> listeners = new ArrayList<>();

        AutoCloseable subscribe(Runnable r) {
            listeners.add(r);
            return () -> listeners.remove(r);
        }
    }

    public static void main(String[] args) throws Exception {
        Publisher publisher = new Publisher();           // lives as long as the application

        for (int i = 0; i < 1000; i++) {
            byte[] sessionData = new byte[1024];
            // A listener that is never removed keeps its data alive
            publisher.subscribe(() -> sessionData.clone());       // never removed: LEAK
        }
        System.out.println("leaked listeners: " + publisher.listeners.size());
        publisher.listeners.clear();

        for (int i = 0; i < 1000; i++) {
            byte[] sessionData = new byte[1024];
            // Closing the subscription removes it
            try (var subscription = publisher.subscribe(() -> sessionData.clone())) {
                // use the session
            }
        }
        System.out.println("after unsubscribing: " + publisher.listeners.size());
    }
}
