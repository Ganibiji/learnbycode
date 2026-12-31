import java.util.Objects;

public class Main {
    record Email(String address) {
        // Compact constructor: validate and clean the input
        Email {
            Objects.requireNonNull(address, "address");
            address = address.strip().toLowerCase();        // normalise
            if (!address.matches("[^@\\s]+@[^@\\s]+")) {
                throw new IllegalArgumentException("invalid email: " + address);
            }
        }                                                   // fields assigned here automatically
    }

    public static void main(String[] args) {
        System.out.println(new Email("  Asha@ACME.com "));
        System.out.println(new Email("a@b").equals(new Email("A@B")));
        try {
            new Email("nope");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Email(null);
        } catch (NullPointerException e) {
            System.out.println("NPE: " + e.getMessage());
        }
    }
}
