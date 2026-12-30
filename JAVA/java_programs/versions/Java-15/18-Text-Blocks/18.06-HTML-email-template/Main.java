import java.util.List;
import java.util.stream.Collectors;

public class Main {
    record Line(String item, int qty) {}

    static String email(String customer, List<Line> lines) {
        // Build one table row per line item
        String rows = lines.stream()
                .map(l -> "    <tr><td>%s</td><td>%d</td></tr>".formatted(l.item(), l.qty()))
                .collect(Collectors.joining("\n"));
        // Put the rows into the page template
        return """
                <h1>Thanks, %s</h1>
                <table>
                %s
                </table>
                """.formatted(customer, rows);
    }

    public static void main(String[] args) {
        System.out.print(email("Asha", List.of(new Line("Pen", 2), new Line("Bag", 1))));
    }
}
