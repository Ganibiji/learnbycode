public class Main {
    public static void main(String[] args) {
        // The variable type is abstract, the object is a Circle
        Shape shape = new Circle(2);
        shape.print();
        ((Drawable) shape).draw();
    }
}

interface Drawable {
    void draw();
}

abstract class Shape {
    abstract double area();
    void print() { System.out.printf("Area: %.2f%n", area()); }
}

class Circle extends Shape implements Drawable {
    private final double r;
    Circle(double r) { this.r = r; }
    @Override double area() { return Math.PI * r * r; }
    @Override public void draw() { System.out.println("Drawing circle"); }
}
