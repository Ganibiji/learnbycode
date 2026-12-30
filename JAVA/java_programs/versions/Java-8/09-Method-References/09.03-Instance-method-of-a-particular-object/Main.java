import java.util.*;
import java.util.function.*;

public class Main {
    static class Ledger {
        private final String name;
        private int total;
        Ledger(String name) { this.name = name; }
        // Adds to the running total
        void add(int amount) { total += amount; }
        String summary() { return name + "=" + total; }
    }

    public static void main(String[] args) {
        Ledger ledger = new Ledger("cash");
        // The method is tied to the ledger object
        Consumer<Integer> add = ledger::add;          // bound to THIS object
        Supplier<String> summary = ledger::summary;

        List.of(5, 10, 20).forEach(add);
        System.out.println(summary.get());

        String text = "first";
        Supplier<Integer> length = text::length;      // binds the current object
        text = "a much longer value";
        System.out.println(length.get());             // still the length of "first"

        Set<String> allowed = Set.of("GET", "HEAD");
        System.out.println(List.of("GET", "POST").stream().filter(allowed::contains).toList());
    }
}
