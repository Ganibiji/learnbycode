public class Main {
    // Before Java 16: test, then cast
    static String old(Object o) {
        if (o instanceof Integer) {
            Integer i = (Integer) o;              // repeat the type, cast by hand
            return "int " + (i + 1);
        }
        return "other";
    }

    // Pattern matching: test and declare the variable in one step
    static String modern(Object o) {
        if (o instanceof Integer i) return "int " + (i + 1);
        if (o instanceof String s)  return "string of " + s.length();
        if (o instanceof int[] a)   return "array of " + a.length;
        if (o == null)              return "null";   // instanceof is false for null
        return "other " + o.getClass().getSimpleName();
    }

    public static void main(String[] args) {
        System.out.println(old(41));
        for (Object o : new Object[]{41, "java", new int[3], 2.5, null}) {
            System.out.println(modern(o));
        }
    }
}
