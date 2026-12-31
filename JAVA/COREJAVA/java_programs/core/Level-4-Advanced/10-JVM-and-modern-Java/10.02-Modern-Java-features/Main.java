public class Main {
    sealed interface Shape permits Square, Circle {}
    record Square(int side) implements Shape {}
    record Circle(int radius) implements Shape {}

    // switch takes the record apart and checks a condition
    static String describe(Shape s) {
        return switch (s) {
            case Square(int side) -> "square " + side;
            case Circle(int r) when r > 10 -> "big circle";
            case Circle(int r) -> "circle " + r;
        };
    }

    public static void main(String[] args) {
        var json = """
                {"name": "Java"}""";
        System.out.println(json);
        System.out.println(describe(new Square(3)));
        System.out.println(describe(new Circle(20)));
    }
}
