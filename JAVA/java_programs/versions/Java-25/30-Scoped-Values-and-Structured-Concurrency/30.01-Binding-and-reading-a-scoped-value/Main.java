public class Main {
    // A value shared with the methods called inside a scope
    static final ScopedValue<String> USER = ScopedValue.newInstance();

    static void service() { repository(); }                 // no parameter passed along
    static void repository() {
        System.out.println("query for " + USER.orElse("anonymous"));
    }

    public static void main(String[] args) {
        repository();
        // Bound only while run() is executing
        ScopedValue.where(USER, "asha").run(Main::service);
        System.out.println("bound after scope: " + USER.isBound());
        try {
            USER.get();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("not bound here");
        }
    }
}
