import java.util.*;

public class Main {
    interface Discount { double apply(double price); }

    static class Checkout {                                  // never edited for new discounts
        double pay(double price, List<Discount> discounts) {
            // Apply every discount in turn
            for (Discount d : discounts) price = d.apply(price);
            return price;
        }
    }

    public static void main(String[] args) {
        Discount festive = p -> p * 0.9;
        Discount coupon = p -> p - 50;                       // added without touching Checkout
        System.out.println(new Checkout().pay(1000, List.of(festive, coupon)));
    }
}
