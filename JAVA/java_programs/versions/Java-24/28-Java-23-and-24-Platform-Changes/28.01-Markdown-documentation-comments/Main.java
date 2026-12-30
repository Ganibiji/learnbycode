public class Main {
    // Markdown documentation comment
    /// Adds two amounts.
    ///
    /// - throws `ArithmeticException` on **overflow**
    /// - see [Math#addExact(int, int)]
    ///
    /// @param a first amount
    /// @param b second amount
    /// @return the sum
    static int add(int a, int b) {
        return Math.addExact(a, b);
    }

    public static void main(String[] args) {
        System.out.println(add(2, 3));
        try {
            add(Integer.MAX_VALUE, 1);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
