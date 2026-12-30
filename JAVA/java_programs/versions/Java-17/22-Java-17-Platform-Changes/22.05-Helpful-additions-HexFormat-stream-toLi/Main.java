import java.util.HexFormat;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        // Format bytes as hex text and parse it back
        HexFormat hex = HexFormat.ofDelimiter(":").withUpperCase();
        String mac = hex.formatHex(new byte[]{10, -1, 0, 127});
        System.out.println(mac);
        System.out.println(java.util.Arrays.toString(hex.parseHex(mac)));

        List<String> names = Stream.of("a", "b").toList();     // Java 16
        System.out.println(names);
    }
}
