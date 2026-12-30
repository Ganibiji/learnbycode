public class Main {
    record Point(int x, int y) {}

    static String where(Object o) {
        if (o instanceof Point(int x, int y) && x == y) {       // works with instanceof too
            return "on the diagonal at " + x;
        }
        return switch (o) {
            // A record pattern takes the record apart
            case Point(int x, int y) when x == 0 && y == 0 -> "origin";
            case Point(var x, var y) -> "point " + x + "," + y;
            default -> "not a point";
        };
    }

    public static void main(String[] args) {
        System.out.println(where(new Point(2, 2)));
        System.out.println(where(new Point(0, 1)));
        System.out.println(where(new Point(0, 0)));
        System.out.println(where("?"));
    }
}
