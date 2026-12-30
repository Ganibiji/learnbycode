public class Main {
    record Money(long amount, String currency) {
        // Every extra constructor must call the main one
        Money(long amount) {                  // convenience constructor
            this(amount, "INR");
        }
        static Money zero() { return new Money(0); }
    }

    record Range(int low, int high) {
        // Swaps the values if they arrive in the wrong order
        Range(int low, int high) {            // explicit canonical constructor
            if (low > high) { int t = low; low = high; high = t; }
            this.low = low;                   // must assign every field
            this.high = high;
        }
    }

    public static void main(String[] args) {
        System.out.println(new Money(500));
        System.out.println(new Money(20, "USD"));
        System.out.println(Money.zero());
        System.out.println(new Range(9, 3));
    }
}
