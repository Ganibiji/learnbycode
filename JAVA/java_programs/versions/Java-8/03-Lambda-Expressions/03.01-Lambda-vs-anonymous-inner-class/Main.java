// Compares what 'this' means inside an anonymous class and inside a lambda
public class Main {
    private final String owner = "Main instance";

    interface Greeter { String greet(); }

    // Create both versions and print what each one sees
    void compare() {
        // Old way: a new anonymous class. 'this' is the anonymous object.
        Greeter anonymous = new Greeter() {
            private final String owner = "anonymous object";
            @Override
            public String greet() {
                return "this.owner = " + this.owner;
            }
        };

        // Lambda: no new scope. 'this' is still the enclosing Main object.
        Greeter lambda = () -> "this.owner = " + this.owner;

        System.out.println("Anonymous -> " + anonymous.greet());
        System.out.println("Lambda    -> " + lambda.greet());

        // The anonymous class has its own class file (Main$1).
        // The lambda class is generated at run time by the JVM.
        System.out.println("Anonymous is anonymous class: " + anonymous.getClass().isAnonymousClass());
        System.out.println("Lambda is anonymous class:    " + lambda.getClass().isAnonymousClass());
    }

    // Entry point: an object is needed so that 'this' exists
    public static void main(String[] args) {
        new Main().compare();
    }
}
