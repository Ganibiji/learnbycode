public class Main {
    public static void main(String[] args) {
        // Dividing by zero throws an exception
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Always runs");
        }
        // One catch block can handle two exception types
        try {
            Object o = "text";
            Integer n = (Integer) o;
        } catch (ClassCastException | NullPointerException e) {
            System.out.println(e.getClass().getSimpleName());
        }
    }
}
