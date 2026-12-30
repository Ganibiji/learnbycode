import module java.base;
import module java.desktop;
import java.util.List;             // without this, 'List' would be ambiguous with java.awt.List

public class Main {
    public static void main(String[] args) {
        // An ambiguous name needs a single-type import to resolve
        List<String> list = List.of("resolved");
        System.out.println(list);
        System.out.println(java.awt.Color.RED.getRed());
    }
}
