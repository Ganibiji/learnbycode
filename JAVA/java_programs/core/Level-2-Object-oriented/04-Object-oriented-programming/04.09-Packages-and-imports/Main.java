import java.util.ArrayList;
import static java.lang.Math.max;

public class Main {
    public static void main(String[] args) {
        // Use the short name thanks to the import
        ArrayList<String> list = new ArrayList<>();
        list.add("imported");
        System.out.println(list + " " + max(3, 9));
        java.time.Year year = java.time.Year.of(2024);   // full name, no import
        System.out.println(year.isLeap());
    }
}
