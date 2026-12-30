public class Main {
    static long work(int n) {
        long x = 0;
        for (int i = 0; i < n; i++) x += (i ^ (x << 1)) & 1023;
        return x;
    }

    public static void main(String[] args) {
        long sink = 0;
        // Later rounds are faster as the JIT compiles the method
        for (int round = 1; round <= 8; round++) {
            long start = System.nanoTime();
            for (int i = 0; i < 200; i++) sink += work(10_000);
            System.out.println("round " + round + ": " + (System.nanoTime() - start) / 1_000 + " us");
        }
        System.out.println(sink != 0);          // use the result so it is not removed
        // Try: java -Xint Main.java   (interpreter only) and compare
    }
}
