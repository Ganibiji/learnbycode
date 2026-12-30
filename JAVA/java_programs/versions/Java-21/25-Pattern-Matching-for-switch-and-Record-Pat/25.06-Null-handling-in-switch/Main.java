public class Main {
    static String withNullCase(String s) {
        return switch (s) {
            // null can be handled as its own case
            case null -> "nothing";
            case "yes", "y" -> "affirmative";
            default -> "something else";
        };
    }

    static String combined(Object o) {
        return switch (o) {
            case Integer i -> "number";
            case null, default -> "null or other";
        };
    }

    public static void main(String[] args) {
        System.out.println(withNullCase(null));
        System.out.println(withNullCase("y"));
        System.out.println(combined(null));
        System.out.println(combined(3));

        Object o = null;
        try {
            switch (o) {                                   // no 'case null'
                default -> System.out.println("not reached");
            }
        } catch (NullPointerException e) {
            System.out.println("NPE: default alone does not match null");
        }
    }
}
