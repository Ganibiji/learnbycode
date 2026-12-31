import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();        // diamond
        list.add("seven");
        int big = 1_000_000;                          // underscores in numbers
        int bits = 0b1010;                            // binary literal
        System.out.println(list + " " + big + " " + bits);
        // switch on a String
        switch (list.get(0)) {
            case "seven": System.out.println("Java 7"); break;
            default: System.out.println("other");
        }
        // One catch for two exception types
        try {
            Integer.parseInt("x");
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("bad number");
        }
    }
}
