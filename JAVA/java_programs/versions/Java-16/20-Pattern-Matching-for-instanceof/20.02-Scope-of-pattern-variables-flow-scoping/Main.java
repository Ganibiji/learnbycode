public class Main {
    static int length(Object o) {
        // Early return keeps the variable in scope afterwards
        if (!(o instanceof String s)) {
            return -1;                      // s is NOT in scope here
        }
        return s.length();                  // s IS in scope: we only get here if it matched
    }

    static String describe(Object o) {
        String label = o instanceof Number n ? "number " + n.intValue() : "not a number";
        return label;
    }

    public static void main(String[] args) {
        System.out.println(length("scope"));
        System.out.println(length(10));
        System.out.println(describe(3.9));
        System.out.println(describe("x"));
    }
}
