public class Main {
    public static void main(String[] args) {
        // repeat() builds rulers and padding
        System.out.println("=".repeat(20));
        String[][] rows = {{"Item", "Qty"}, {"Pen", "10"}, {"Notebook", "3"}};
        for (String[] row : rows) {
            System.out.println(row[0] + ".".repeat(12 - row[0].length()) + row[1]);
        }
        System.out.println("=".repeat(20));
        System.out.println("[" + "ab".repeat(0) + "]");
    }
}
