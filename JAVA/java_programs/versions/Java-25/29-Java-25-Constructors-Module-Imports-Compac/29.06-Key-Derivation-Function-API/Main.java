import javax.crypto.KDF;
import javax.crypto.spec.HKDFParameterSpec;
import java.util.HexFormat;

public class Main {
    public static void main(String[] args) throws Exception {
        KDF hkdf = KDF.getInstance("HKDF-SHA256");
        byte[] secret = "shared-secret".getBytes();
        byte[] salt = "salt".getBytes();

        // Derive a different key for each purpose
        for (String purpose : new String[]{"encrypt", "sign", "encrypt"}) {
            var params = HKDFParameterSpec.ofExtract()
                    .addIKM(secret)
                    .addSalt(salt)
                    .thenExpand(purpose.getBytes(), 8);
            System.out.println(purpose + " " + HexFormat.of().formatHex(hkdf.deriveData(params)));
        }
    }
}
