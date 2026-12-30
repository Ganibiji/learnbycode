public class Main {
    static void check(int value) {
        // The pattern matches only if no information is lost
        if (value instanceof byte b) {
            System.out.println(value + " fits in a byte: " + b);
        } else {
            System.out.println(value + " does not fit; a cast would give " + (byte) value);
        }
    }

    public static void main(String[] args) {
        check(100);
        check(1000);
        double price = 19.0;
        System.out.println(price instanceof int i ? "whole number " + i : "fraction");
        System.out.println(16_777_217 instanceof float f ? "exact" : "float would lose precision");
    }
}
