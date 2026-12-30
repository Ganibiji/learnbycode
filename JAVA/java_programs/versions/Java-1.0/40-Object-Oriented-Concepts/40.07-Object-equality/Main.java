import java.util.Objects;

public class Main {
    static class Point {
        final int x, y;
        Point(int x, int y) { this.x = x; this.y = y; }
        // Compare field values, not references
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;   // keeps symmetry with subclasses
            Point p = (Point) o;
            return x == p.x && y == p.y;
        }
        @Override public int hashCode() { return Objects.hash(x, y); }
    }

    public static void main(String[] args) {
        Point a = new Point(1, 2), b = new Point(1, 2);
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a.hashCode() == b.hashCode());

        Integer small1 = 127, small2 = 127, big1 = 1000, big2 = 1000;
        System.out.println(small1 == small2);               // cached range
        System.out.println(big1 == big2);                   // different objects
        System.out.println(big1.equals(big2));
        System.out.println(Objects.equals(null, null));
    }
}
