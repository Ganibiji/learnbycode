public class Main {
    static class Base {
        String field = "base field";
        static String stat() { return "base static"; }
        String inst() { return "base instance"; }
    }
    static class Derived extends Base {
        String field = "derived field";
        static String stat() { return "derived static"; }
        @Override String inst() { return "derived instance"; }
    }

    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }

    public static void main(String[] args) {
        Base ref = new Derived();
        // Which parts are decided by the object, which by the variable type
        System.out.println(ref.inst());     // run time: the object decides
        System.out.println(ref.field);      // compile time: the reference type decides
        System.out.println(Base.stat());    // static methods are hidden, not overridden
        System.out.println(add(1, 2) + " " + add(1, 2.5));
    }
}
