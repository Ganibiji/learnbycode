import java.lang.ref.Cleaner;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class Main {
    static class Base {
        Base() { print(); }                              // called before Child fields are set
        void print() {}
    }
    // Shows the order of field and constructor initialisation
    static class Child extends Base {
        String name = "initialised";
        Child() { super(); System.out.println("constructor sees " + name); }
        @Override void print() { System.out.println("during super(): " + name); }
    }

    public static void main(String[] args) throws InterruptedException {
        new Child();

        // Run cleanup after an object becomes unreachable
        CountDownLatch cleaned = new CountDownLatch(1);
        Cleaner cleaner = Cleaner.create();                    // replacement for finalize()
        cleaner.register(new Object(), cleaned::countDown);    // action must not reference the object
        for (int i = 0; i < 50 && cleaned.getCount() > 0; i++) {
            System.gc();
            cleaned.await(20, TimeUnit.MILLISECONDS);
        }
        System.out.println("cleaner ran: " + (cleaned.getCount() == 0));
    }
}
