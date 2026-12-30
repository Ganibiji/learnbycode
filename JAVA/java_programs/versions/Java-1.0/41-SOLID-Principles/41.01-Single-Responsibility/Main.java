import java.util.*;

public class Main {
    record Invoice(String id, double amount) {}

    // One class for each responsibility
    static class TaxCalculator  { double total(Invoice i) { return i.amount() * 1.18; } }
    static class InvoiceStore   { final List<Invoice> rows = new ArrayList<>(); void save(Invoice i) { rows.add(i); } }
    static class InvoicePrinter { String print(Invoice i, double total) { return "%s total %.2f".formatted(i.id(), total); } }

    public static void main(String[] args) {
        Invoice invoice = new Invoice("INV-1", 100);
        InvoiceStore store = new InvoiceStore();
        double total = new TaxCalculator().total(invoice);      // tax rules change here only
        store.save(invoice);                                    // storage changes here only
        System.out.println(new InvoicePrinter().print(invoice, total));
        System.out.println("stored " + store.rows.size());
    }
}
