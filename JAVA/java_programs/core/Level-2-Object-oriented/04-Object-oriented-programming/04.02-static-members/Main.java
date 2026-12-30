public class Main {
    public static void main(String[] args) {
        // Each new object increases the shared counter
        new Ticket();
        new Ticket();
        System.out.println("Sold: " + Ticket.count());
    }
}

class Ticket {
    private static int sold;
    static { System.out.println("class loaded"); }
    Ticket() { sold++; }
    static int count() { return sold; }
}
