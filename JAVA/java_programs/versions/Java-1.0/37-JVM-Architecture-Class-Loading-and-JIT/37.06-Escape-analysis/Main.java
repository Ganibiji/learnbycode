import java.lang.management.ManagementFactory;

public class Main {
    record Point(int x, int y) {}

    static long sum(int n) {
        long total = 0;
        for (int i = 0; i < n; i++) {
            // The JIT can avoid allocating objects that stay local
            Point p = new Point(i, i + 1);      // never escapes this iteration
            total += p.x() + p.y();
        }
        return total;
    }

    public static void main(String[] args) {
        var bean = (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();
        for (int round = 1; round <= 6; round++) {
            long before = bean.getCurrentThreadAllocatedBytes();
            sum(2_000_000);
            System.out.println("round " + round + " allocated KB: "
                    + (bean.getCurrentThreadAllocatedBytes() - before) / 1024);
        }
        // Compare with: java -XX:-DoEscapeAnalysis Main.java
    }
}
