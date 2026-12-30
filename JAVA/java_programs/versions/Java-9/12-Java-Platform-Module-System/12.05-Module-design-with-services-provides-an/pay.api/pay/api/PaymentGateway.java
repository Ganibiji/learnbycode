package pay.api;

public interface PaymentGateway {
    String name();
    String charge(int amount);
}
