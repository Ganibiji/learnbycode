package shop.orders;

import shop.money.Money;

// Its public method returns a type from another module
public class OrderService {
    public Money total(int items) { return new Money(items * 12_550L); }
}
