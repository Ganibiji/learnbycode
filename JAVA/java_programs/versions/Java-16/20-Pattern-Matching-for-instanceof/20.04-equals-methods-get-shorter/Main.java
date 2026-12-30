import java.util.Objects;

public class Main {
    static final class Sku {
        private final String code;
        private final int size;
        Sku(String code, int size) { this.code = code; this.size = size; }

        // equals in one expression with a pattern variable
        @Override public boolean equals(Object o) {
            return o instanceof Sku other
                    && size == other.size
                    && code.equals(other.code);
        }

        @Override public int hashCode() { return Objects.hash(code, size); }
    }

    public static void main(String[] args) {
        System.out.println(new Sku("A", 1).equals(new Sku("A", 1)));
        System.out.println(new Sku("A", 1).equals(new Sku("A", 2)));
        System.out.println(new Sku("A", 1).equals("A"));
        System.out.println(new Sku("A", 1).equals(null));
    }
}
