public class Main {
    sealed interface Payment permits Card, Upi, Cash {}
    record Card(String last4, boolean international) implements Payment {}
    record Upi(String id) implements Payment {}
    record Cash() implements Payment {}

    static double fee(Payment p, double amount) {
        // The sealed type lets the compiler check every case
        return switch (p) {                                   // no default needed
            case Card(var n, var intl) when intl -> amount * 0.03;
            case Card c -> amount * 0.02;
            case Upi u  -> 0;
            case Cash c -> 10;
        };
    }

    public static void main(String[] args) {
        for (Payment p : new Payment[]{new Card("4242", true), new Card("1111", false),
                new Upi("asha@bank"), new Cash()}) {
            System.out.println(p + " fee=" + fee(p, 1000));
        }
    }
}
