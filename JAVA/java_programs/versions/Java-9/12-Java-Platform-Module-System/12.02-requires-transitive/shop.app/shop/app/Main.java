package shop.app;

import shop.money.Money;
import shop.orders.OrderService;

public class Main {
    public static void main(String[] args) {
        // Money is usable here because of 'requires transitive'
        Money total = new OrderService().total(3);
        System.out.println(total);
        System.out.println(Main.class.getModule().canRead(Money.class.getModule()));
    }
}
