import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<Integer> readings = List.of(2, 4, 6, 9, 8, 2);

        // takeWhile stops at the first mismatch, dropWhile starts there
        System.out.println("takeWhile " + readings.stream().takeWhile(n -> n % 2 == 0).toList());
        System.out.println("dropWhile " + readings.stream().dropWhile(n -> n % 2 == 0).toList());
        System.out.println("filter    " + readings.stream().filter(n -> n % 2 == 0).toList());

        // Bounded iterate: like a for loop
        System.out.println(Stream.iterate(100, n -> n > 10, n -> n / 2).toList());

        // Read a header block from "log lines" until the first blank line
        System.out.println(Stream.of("Host: a", "Type: json", "", "body").takeWhile(l -> !l.isEmpty()).toList());
    }
}
