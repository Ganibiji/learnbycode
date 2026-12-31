public class Main {
    // Two small interfaces instead of one large one
    interface Printer { String print(String doc); }
    interface Scanner { String scan(); }

    static class BasicPrinter implements Printer {                  // no dummy scan() needed
        public String print(String doc) { return "printed " + doc; }
    }
    static class OfficeMachine implements Printer, Scanner {
        public String print(String doc) { return "office printed " + doc; }
        public String scan() { return "scanned page"; }
    }

    static void archive(Scanner scanner) { System.out.println("archiving " + scanner.scan()); }

    public static void main(String[] args) {
        System.out.println(new BasicPrinter().print("cv.pdf"));
        OfficeMachine machine = new OfficeMachine();
        System.out.println(machine.print("report"));
        archive(machine);
        // archive(new BasicPrinter());     // compile error, caught early
    }
}
