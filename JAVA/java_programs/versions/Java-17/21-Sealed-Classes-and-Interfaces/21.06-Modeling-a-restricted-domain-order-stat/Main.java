public class Main {
    // The order can only be in one of these states
    sealed interface OrderState {}
    record Draft() implements OrderState {}
    record Paid(String paymentRef) implements OrderState {}
    record Shipped(String tracking) implements OrderState {}
    record Cancelled(String reason) implements OrderState {}

    // Each step is allowed only from the right state
    static OrderState pay(OrderState state, String ref) {
        if (state instanceof Draft) return new Paid(ref);
        throw new IllegalStateException("cannot pay from " + state);
    }

    static OrderState ship(OrderState state) {
        if (state instanceof Paid p) return new Shipped("TRK-" + p.paymentRef());
        throw new IllegalStateException("cannot ship from " + state);
    }

    public static void main(String[] args) {
        OrderState s = new Draft();
        System.out.println(s);
        s = pay(s, "P42");
        System.out.println(s);
        s = ship(s);
        System.out.println(s);
        try {
            ship(new Cancelled("out of stock"));
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
