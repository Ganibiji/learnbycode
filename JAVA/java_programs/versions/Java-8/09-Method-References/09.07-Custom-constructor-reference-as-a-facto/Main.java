import java.util.Map;
import java.util.function.Function;

public class Main {
    interface Notifier { String send(); }
    record Email(String to) implements Notifier { public String send() { return "email to " + to; } }
    record Sms(String to) implements Notifier { public String send() { return "sms to " + to; } }

    @FunctionalInterface
    interface NotifierFactory { Notifier create(String to); }      // custom constructor shape

    // A lookup table from type name to constructor
    static final Map<String, NotifierFactory> REGISTRY = Map.of("email", Email::new, "sms", Sms::new);

    // Factory method: pick the constructor, then call it
    static Notifier create(String type, String to) {
        NotifierFactory factory = REGISTRY.get(type);
        if (factory == null) throw new IllegalArgumentException("unknown type " + type);
        return factory.create(to);
    }

    public static void main(String[] args) {
        // Create two different notifiers through the same method
        System.out.println(create("email", "asha@acme.com").send());
        System.out.println(create("sms", "+91-000").send());

        Function<String, Notifier> direct = Email::new;            // standard interfaces work too
        System.out.println(direct.apply("ops").send());
    }
}
