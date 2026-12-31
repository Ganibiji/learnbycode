public class Main {
    record Point(int x, int y) {}

    public static void main(String[] args) {
        // Two records with the same values are equal
        Point a = new Point(1, 2);
        Point b = new Point(1, 2);

        System.out.println(a);                        // generated toString
        System.out.println(a.x() + a.y());            // accessors have no 'get' prefix
        System.out.println(a.equals(b) + " " + (a == b));
        System.out.println(a.hashCode() == b.hashCode());
        System.out.println(Point.class.getSuperclass().getSimpleName());
        for (var component : Point.class.getRecordComponents()) {
            System.out.println(component.getType().getSimpleName() + " " + component.getName());
        }
    }
}
