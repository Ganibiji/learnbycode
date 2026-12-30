public class Main {
    static class Box { int value; Box(int v) { value = v; } }

    // Shows what a method can and cannot change for its caller
    static void change(int primitive, Box box) {
        primitive = 99;                 // local copy on this frame's stack
        box.value = 99;                 // same heap object as the caller's
        box = new Box(-1);              // only the local reference changes
    }

    static int depth = 0;
    static void recurse() { depth++; recurse(); }

    public static void main(String[] args) {
        int n = 1;
        Box b = new Box(1);
        change(n, b);
        System.out.println(n + " " + b.value);      // Java passes values, including reference values

        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("stack overflow after more than 1000 frames: " + (depth > 1000));
        }
    }
}
