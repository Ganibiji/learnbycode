import java.util.List;

public class Main {
    record Order(String id, Customer customer, double total) {}
    record Customer(String name, String city) {}

    public static void main(String[] args) {
        Object o = new Order("O-1", new Customer("Asha", "Pune"), 450);

        // _ marks a value you do not need
        if (o instanceof Order(_, Customer(var name, _), _)) {    // only the name is needed
            System.out.println("customer " + name);
        }

        int count = 0;
        for (var _ : List.of(1, 2, 3)) count++;                   // unused loop variable
        System.out.println(count);

        try {
            Integer.parseInt("x");
        } catch (NumberFormatException _) {                       // unused exception
            System.out.println("not a number");
        }
    }
}
