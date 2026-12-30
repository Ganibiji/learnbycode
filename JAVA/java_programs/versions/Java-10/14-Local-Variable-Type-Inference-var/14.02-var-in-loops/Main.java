import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        // var works in for and for-each loops
        for (var i = 0; i < 3; i++) {                    // int
            System.out.print(i);
        }
        System.out.println();

        var stock = new TreeMap<String, Integer>(Map.of("pen", 4, "ink", 9));
        for (var entry : stock.entrySet()) {             // Map.Entry<String,Integer>
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
    }
}
