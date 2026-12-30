public class Main {
    public static void main(String[] args) {
        String a = "java";
        String b = "java";
        // Literals are pooled; new and run-time joins are not
        String c = new String("java");
        String part = "ja";
        String d = part + "va";                  // built at run time
        final String constant = "ja";
        String e = constant + "va";              // folded at compile time

        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a == d);
        System.out.println(a == e);
        System.out.println(a == d.intern());
        System.out.println(a.equals(c));         // always compare contents with equals
    }
}
