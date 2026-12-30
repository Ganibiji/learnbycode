package pay.app;

import java.util.ServiceLoader;
import pay.api.PaymentGateway;

public class Main {
    public static void main(String[] args) {
        // ServiceLoader finds implementations without naming them
        for (PaymentGateway gateway : ServiceLoader.load(PaymentGateway.class)) {
            System.out.println("found " + gateway.name());
            System.out.println(gateway.charge(499));
        }
    }
}
