import java.util.HashMap;
import java.util.Map;

public class Main {
    // Records make good map keys
    record RateKey(String from, String to) {}

    public static void main(String[] args) {
        Map<RateKey, Double> rates = new HashMap<>();
        rates.put(new RateKey("USD", "INR"), 83.0);
        rates.put(new RateKey("INR", "USD"), 0.012);

        System.out.println(rates.get(new RateKey("USD", "INR")));   // equal by value
        System.out.println(rates.containsKey(new RateKey("EUR", "INR")));
        rates.merge(new RateKey("USD", "INR"), 1.0, Double::sum);
        System.out.println(rates.get(new RateKey("USD", "INR")));
    }
}
