import java.security.SecureRandom;
import java.util.HexFormat;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        // Fast, per thread, not for secrets
        System.out.println(ThreadLocalRandom.current().nextInt(100));

        // Session tokens, OTPs, keys
        byte[] token = new byte[16];
        new SecureRandom().nextBytes(token);
        System.out.println(HexFormat.of().formatHex(token));     // HexFormat: Java 17
    }
}
