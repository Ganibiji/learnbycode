public class Main {
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }
    static int total(int... numbers) {          // varargs
        int sum = 0;
        for (int n : numbers) sum += n;
        return sum;
    }
    static void change(int x, int[] box) { x = 99; box[0] = 99; }
    static int factorial(int n) { return n <= 1 ? 1 : n * factorial(n - 1); }

    public static void main(String[] args) {
        // Call each method
        System.out.println(add(2, 3) + " " + add(2.5, 3.5) + " " + total(1, 2, 3, 4));
        int x = 1;
        int[] box = {1};
        // x stays the same, the array content changes
        change(x, box);
        System.out.println(x + " " + box[0]);
        System.out.println(factorial(5));
    }
}
