public class Main {
    static class Printer {
        // Overload and override in one example
        String print(Object o)  { return "Printer.print(Object)"; }
        String print(String s)  { return "Printer.print(String)"; }     // overload
    }
    static class Laser extends Printer {
        @Override String print(Object o) { return "Laser.print(Object)"; }  // override
    }

    public static void main(String[] args) {
        Printer p = new Laser();
        Object text = "hi";
        System.out.println(p.print(text));    // overload chosen by static type Object, body by run-time class
        System.out.println(p.print("hi"));    // String overload, not overridden
    }
}
