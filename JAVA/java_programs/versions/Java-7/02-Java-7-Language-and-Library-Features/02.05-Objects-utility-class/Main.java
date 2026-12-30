import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        String a = null;
        // These work even when a value is null
        System.out.println(Objects.equals(a, "x"));
        System.out.println(Objects.toString(a, "none"));
        System.out.println(Objects.hash("asha", 30) == Objects.hash("asha", 30));

        // Fail early with a clear message
        try {
            Objects.requireNonNull(a, "name is required");
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
