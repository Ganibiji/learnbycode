public class Main {
    public static void main(String[] args) {
        int i = 100;
        double d = i;                 // widening: automatic
        int back = (int) 9.99;        // narrowing: cast, drops the decimals
        byte b = (byte) 130;          // overflows
        System.out.println(d + " " + back + " " + b);
        // Text to number, and number to text
        System.out.println(Integer.parseInt("42") + 1);
        System.out.println(String.valueOf(42) + 1);
    }
}
