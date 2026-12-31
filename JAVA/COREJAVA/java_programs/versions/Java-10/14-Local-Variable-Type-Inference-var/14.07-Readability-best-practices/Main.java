import java.util.*;

public class Main {
    record Invoice(String id, double amount) {}

    static List<Invoice> findOverdueInvoices() {
        return List.of(new Invoice("I-1", 500), new Invoice("I-2", 250));
    }

    public static void main(String[] args) {
        // Good: the name and the right side make the type obvious
        var overdueInvoices = findOverdueInvoices();
        var totalByCustomer = new LinkedHashMap<String, Double>();

        // Poor: 'var d = process();' tells the reader nothing. Prefer a clear name or explicit type.
        double totalOverdue = 0;        // explicit: avoids accidentally inferring int
        for (var invoice : overdueInvoices) {
            totalOverdue += invoice.amount();
            totalByCustomer.put(invoice.id(), invoice.amount());
        }
        System.out.println(totalByCustomer);
        System.out.println(totalOverdue);
    }
}
