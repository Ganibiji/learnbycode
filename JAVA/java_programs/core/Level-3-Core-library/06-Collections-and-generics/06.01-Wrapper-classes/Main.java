public class Main {
    public static void main(String[] args) {
        Integer boxed = 10;
        // Unboxing: Integer to int
        int plain = boxed;
        System.out.println(plain + boxed);
        // Small values are cached, large ones are not
        Integer a = 127, b = 127, c = 1000, d = 1000;
        System.out.println((a == b) + " " + (c == d) + " " + c.equals(d));
        System.out.println(Integer.toBinaryString(10) + " " + Double.parseDouble("2.5"));
    }
}
