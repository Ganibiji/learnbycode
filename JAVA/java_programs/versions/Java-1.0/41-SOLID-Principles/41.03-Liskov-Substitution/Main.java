public class Main {
    // Violation: a Square that extends a mutable Rectangle breaks callers' expectations
    static class Rectangle {
        protected int w, h;
        void setWidth(int v) { w = v; }
        void setHeight(int v) { h = v; }
        int area() { return w * h; }
    }
    static class Square extends Rectangle {
        @Override void setWidth(int v)  { w = h = v; }
        @Override void setHeight(int v) { w = h = v; }
    }

    // Code written for Rectangle must work for any subclass
    static int resize(Rectangle r) {
        r.setWidth(5);
        r.setHeight(4);
        return r.area();                    // a caller expects 20
    }

    // Fix: immutable siblings with a common abstraction
    interface Shape { int area(); }
    record Rect(int w, int h) implements Shape { public int area() { return w * h; } }
    record Sq(int side) implements Shape { public int area() { return side * side; } }

    public static void main(String[] args) {
        System.out.println("Rectangle: " + resize(new Rectangle()));
        System.out.println("Square:    " + resize(new Square()) + " (broken promise)");
        for (Shape s : new Shape[]{new Rect(5, 4), new Sq(4)}) System.out.println(s + " " + s.area());
    }
}
