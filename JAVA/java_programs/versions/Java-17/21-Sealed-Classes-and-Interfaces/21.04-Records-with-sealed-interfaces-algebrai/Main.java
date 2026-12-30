public class Main {
    // Records are final, so they suit sealed interfaces
    sealed interface Shape {                       // permits is inferred from this file
        double area();
    }
    record Circle(double r) implements Shape {
        public double area() { return Math.PI * r * r; }
    }
    record Rectangle(double w, double h) implements Shape {
        public double area() { return w * h; }
    }
    record Triangle(double base, double height) implements Shape {
        public double area() { return base * height / 2; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(1), new Rectangle(2, 3), new Triangle(4, 5)};
        for (Shape s : shapes) {
            System.out.printf("%s area=%.2f%n", s, s.area());
        }
    }
}
