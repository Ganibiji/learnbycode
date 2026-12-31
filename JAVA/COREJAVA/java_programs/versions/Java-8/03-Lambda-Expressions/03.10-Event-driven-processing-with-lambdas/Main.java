import java.util.*;
import java.util.function.Consumer;

public class Main {
    // The event that is sent to listeners
    record OrderPlaced(String orderId, double amount) {}

    // A tiny publish and subscribe mechanism
    static class EventBus<E> {
        private final List<Consumer<E>> listeners = new ArrayList<>();

        Runnable subscribe(Consumer<E> listener) {
            listeners.add(listener);
            return () -> listeners.remove(listener);       // the "unsubscribe" handle
        }

        // Deliver the event to a copy of the list, so changes during delivery are safe
        void publish(E event) {
            for (Consumer<E> listener : List.copyOf(listeners)) {
                try {
                    listener.accept(event);
                } catch (RuntimeException ex) {            // one bad listener must not stop the rest
                    System.out.println("listener failed: " + ex.getMessage());
                }
            }
        }
    }

    public static void main(String[] args) {
        EventBus<OrderPlaced> bus = new EventBus<>();

        // Register independent listeners
        bus.subscribe(e -> System.out.println("Email receipt for " + e.orderId()));
        Runnable stopAudit = bus.subscribe(e -> System.out.println("Audit " + e.amount()));
        bus.subscribe(e -> {
            if (e.amount() > 500) throw new IllegalStateException("fraud service down");
        });
        bus.subscribe(e -> System.out.println("Reserve stock for " + e.orderId()));

        // Publish, unsubscribe the audit listener, publish again
        bus.publish(new OrderPlaced("A-1", 250));
        stopAudit.run();
        bus.publish(new OrderPlaced("A-2", 900));
    }
}
