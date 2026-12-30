public class Main {
    static String describe(Object o) {
        // switch matches on the type and declares a variable
        return switch (o) {
            case Integer i -> "int " + i;
            case Long l    -> "long " + l;
            case String s  -> "string of length " + s.length();
            case int[] a   -> "int array of " + a.length;
            default        -> "other: " + o.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        for (Object o : new Object[]{1, 2L, "switch", new int[5], 1.5}) {
            System.out.println(describe(o));
        }
    }
}
