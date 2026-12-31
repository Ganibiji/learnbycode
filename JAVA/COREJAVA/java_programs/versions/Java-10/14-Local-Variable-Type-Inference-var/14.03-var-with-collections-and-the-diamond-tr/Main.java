import java.util.*;

public class Main {
    public static void main(String[] args) {
        // With the diamond, give the type on the right side
        var good = new ArrayList<String>();      // ArrayList<String>
        good.add("a");

        var vague = new ArrayList<>();           // ArrayList<Object>!
        vague.add("a");
        vague.add(1);

        var mixed = List.of(1, "two");           // List<Object & Serializable & ...>
        System.out.println(good + " " + vague + " " + mixed);

        good.ensureCapacity(100);                // var keeps the concrete type ArrayList
        System.out.println(good.size());
    }
}
