public class Main {
    static String classify(Object o) {
        return switch (o) {
            // 'when' adds a condition to a case
            case Integer i when i < 0      -> "negative";
            case Integer i when i == 0     -> "zero";
            case Integer i                 -> "positive";      // must come after the guards
            case String s when s.isBlank() -> "blank text";
            case String s                  -> "text";
            default                        -> "unknown";
        };
    }

    public static void main(String[] args) {
        for (Object o : new Object[]{-3, 0, 9, "  ", "hi", 'c'}) {
            System.out.println("[" + o + "] " + classify(o));
        }
    }
}
