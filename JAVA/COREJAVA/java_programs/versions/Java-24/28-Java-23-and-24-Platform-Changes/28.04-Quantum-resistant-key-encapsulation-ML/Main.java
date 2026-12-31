import javax.crypto.KEM;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        // Post-quantum key agreement: encapsulate, then decapsulate
        KeyPair receiver = KeyPairGenerator.getInstance("ML-KEM").generateKeyPair();
        KEM kem = KEM.getInstance("ML-KEM");                        // KEM API: Java 21

        KEM.Encapsulated sent = kem.newEncapsulator(receiver.getPublic()).encapsulate();
        var received = kem.newDecapsulator(receiver.getPrivate()).decapsulate(sent.encapsulation());

        System.out.println("secrets match: " + Arrays.equals(sent.key().getEncoded(), received.getEncoded()));
        System.out.println("secret bytes: " + received.getEncoded().length);
    }
}
