import java.util.HashSet;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        Point a = new Point(1, 2), b = new Point(1, 2);
        System.out.println(a);
        System.out.println((a == b) + " " + a.equals(b));
        // A HashSet uses equals and hashCode to find duplicates
        var set = new HashSet<Point>();
        set.add(a);
        set.add(b);
        System.out.println("Set size: " + set.size());
    }
}

class Point {
    private final int x, y;
    Point(int x, int y) { this.x = x; this.y = y; }
    @Override public boolean equals(Object o) {
        return o instanceof Point p && p.x == x && p.y == y;
    }
    @Override public int hashCode() { return Objects.hash(x, y); }
    @Override public String toString() { return "Point(" + x + ", " + y + ")"; }
}
