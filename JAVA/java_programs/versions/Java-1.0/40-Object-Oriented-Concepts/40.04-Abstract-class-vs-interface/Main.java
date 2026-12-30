public class Main {
    static abstract class Report {
        private final String title;                          // state and constructors
        Report(String title) { this.title = title; }
        // Shared steps here, the variable part in subclasses
        final String render() {                              // template method
            return "== " + title + " ==\n" + body();
        }
        protected abstract String body();
    }

    interface Exportable { default String export() { return "exported"; } }
    interface Auditable  { default String audit()  { return "audited"; } }

    static class SalesReport extends Report implements Exportable, Auditable {   // one class, many interfaces
        SalesReport() { super("Sales"); }
        protected String body() { return "total: 42"; }
    }

    public static void main(String[] args) {
        SalesReport r = new SalesReport();
        System.out.println(r.render());
        System.out.println(r.export() + ", " + r.audit());
    }
}
