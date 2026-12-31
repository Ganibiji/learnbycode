import java.util.Arrays;

public class Main {
    interface Shape { double area(); }

    static class Square implements Shape {
        // Since Java 6 @Override is allowed on interface methods too
        @Override
        public double area() { return 4; }
    }

    public static void main(String[] args) {
        int[] marks = {70, 80, 90};
        // Longer copy is padded with zeros; a range copy takes part of it
        System.out.println(Arrays.toString(Arrays.copyOf(marks, 5)));
        System.out.println(Arrays.toString(Arrays.copyOfRange(marks, 1, 3)));
        System.out.println("".isEmpty());
        System.out.println(new Square().area());
    }
}
