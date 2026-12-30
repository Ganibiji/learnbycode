public class Main {
    static final ScopedValue<String> ROLE = ScopedValue.newInstance();

    public static void main(String[] args) throws Exception {
        String result = ScopedValue.where(ROLE, "user").call(() -> {
            System.out.println("outer " + ROLE.get());
            // An inner scope can rebind the value for its own calls
            ScopedValue.where(ROLE, "admin").run(() -> System.out.println("inner " + ROLE.get()));
            System.out.println("outer again " + ROLE.get());          // no set(): cannot be changed
            return "handled as " + ROLE.get();
        });
        System.out.println(result);
    }
}
