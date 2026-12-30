public class Main {
    static abstract class OpenDiscount {                 // anyone may add subclasses
        abstract int percent();
    }

    static abstract sealed class ClosedDiscount permits Seasonal, Loyalty {
        abstract int percent();
        int apply(int price) { return price - price * percent() / 100; }   // shared behaviour
    }
    static final class Seasonal extends ClosedDiscount { int percent() { return 10; } }
    static final class Loyalty  extends ClosedDiscount { int percent() { return 5; } }

    public static void main(String[] args) {
        // Anyone can create a subclass of an open class
        OpenDiscount rogue = new OpenDiscount() {        // allowed: nothing prevents it
            int percent() { return 100; }
        };
        System.out.println("open type accepted " + rogue.percent() + "%");

        // new ClosedDiscount() { ... }                  // compile error
        System.out.println(new Seasonal().apply(1000));
        System.out.println(new Loyalty().apply(1000));
        System.out.println(ClosedDiscount.class.getPermittedSubclasses().length);
    }
}
