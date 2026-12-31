public class Main {
    static void check(Object o) {
        // Extra conditions can use the matched variable
        if (o instanceof String s && s.length() > 3) {       // s usable on the right of &&
            System.out.println("long string " + s);
        } else if (o instanceof Integer i && i > 0 && i % 2 == 0) {
            System.out.println("positive even " + i);
        } else {
            System.out.println("no match for " + o);
        }
        // if (o instanceof String s || s.isEmpty())  // compile error: s may not be bound
    }

    public static void main(String[] args) {
        check("pattern");
        check("ab");
        check(8);
        check(-8);
    }
}
