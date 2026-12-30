import java.util.*;
import java.util.stream.Collectors;

public class Main {
    record Sale(String region, String product, int units) {}

    public static void main(String[] args) {
        // Long generic types are where var helps most
        var sales = List.of(new Sale("North", "tv", 2), new Sale("South", "tv", 5),
                new Sale("North", "ac", 1), new Sale("North", "tv", 3));

        // Map<String, Map<String, Integer>> written once, by the collectors
        var report = sales.stream().collect(Collectors.groupingBy(Sale::region, TreeMap::new,
                Collectors.groupingBy(Sale::product, TreeMap::new, Collectors.summingInt(Sale::units))));

        for (var region : report.entrySet()) {
            for (var product : region.getValue().entrySet()) {
                System.out.println(region.getKey() + " " + product.getKey() + " " + product.getValue());
            }
        }

        // var can hold a non-denotable anonymous type
        var tally = new Object() { int total; };
        sales.forEach(s -> tally.total += s.units());
        System.out.println("total " + tally.total);
    }
}
