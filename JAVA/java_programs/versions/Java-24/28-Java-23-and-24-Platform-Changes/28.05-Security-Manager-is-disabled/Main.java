import java.lang.management.ManagementFactory;

public class Main {
    @SuppressWarnings("removal")
    public static void main(String[] args) {
        System.out.println(System.getSecurityManager());
        try {
            // The Security Manager can no longer be turned on
            System.setSecurityManager(new SecurityManager());
        } catch (UnsupportedOperationException e) {
            System.out.println("cannot install a SecurityManager");
        }
        System.out.println("isolate untrusted code with processes or containers instead");
    }
}
