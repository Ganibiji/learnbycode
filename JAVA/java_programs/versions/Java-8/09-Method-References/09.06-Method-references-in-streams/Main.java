import java.util.*;
import java.util.stream.Collectors;

public class Main {
    record Invoice(String vendor, double amount, boolean overdue) {
        String label() { return vendor + ":" + amount; }
    }

    public static void main(String[] args) {
        List<Invoice> invoices = Arrays.asList(
                new Invoice("Acme", 500, true), null,
                new Invoice("Zen", 900, false), new Invoice("Bolt", 120, true));

        // Drop nulls, keep overdue, sort by amount, print the label
        invoices.stream()
                .filter(Objects::nonNull)
                .filter(Invoice::overdue)
                .sorted(Comparator.comparingDouble(Invoice::amount))
                .map(Invoice::label)
                .forEach(System.out::println);

        System.out.println(invoices.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.summingDouble(Invoice::amount)));
    }
}
