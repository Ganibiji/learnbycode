package pay.upi;

// One implementation, registered with 'provides'
public class UpiGateway implements pay.api.PaymentGateway {
    public String name() { return "UPI"; }
    public String charge(int amount) { return "charged " + amount + " via UPI"; }
}
