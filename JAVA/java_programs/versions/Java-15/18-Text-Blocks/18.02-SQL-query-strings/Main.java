public class Main {
    // SQL stays readable inside the Java source
    static final String FIND_ORDERS = """
            SELECT o.id, o.total
              FROM orders o
             WHERE o.customer_id = ?
               AND o.status = ?
             ORDER BY o.created_at DESC
            """;

    public static void main(String[] args) {
        System.out.print(FIND_ORDERS);
        System.out.println("placeholders: " + FIND_ORDERS.chars().filter(c -> c == '?').count());
    }
}
