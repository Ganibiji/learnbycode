import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Tax slabs: the key is where each rate starts
        NavigableMap<Integer, String> slabs = new TreeMap<Integer, String>();
        slabs.put(0, "nil");
        slabs.put(500000, "5%");
        slabs.put(1000000, "20%");

        // floor = largest key that is not greater than the value
        System.out.println(slabs.floorEntry(750000).getValue());
        System.out.println(slabs.higherKey(500000));
        System.out.println(slabs.descendingMap());

        NavigableSet<Integer> ids = new TreeSet<Integer>(Arrays.asList(10, 20, 30));
        System.out.println(ids.lower(20) + " " + ids.ceiling(25));
    }
}
