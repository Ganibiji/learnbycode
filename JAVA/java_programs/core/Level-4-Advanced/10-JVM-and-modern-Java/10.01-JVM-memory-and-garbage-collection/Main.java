public class Main {
    static int depth = 0;
    static void recurse() { depth++; recurse(); }

    public static void main(String[] args) {
        // Recursion without an end fills the stack
        try { recurse(); }
        catch (StackOverflowError e) { System.out.println("Stack full after many calls: " + (depth > 1000)); }
        System.out.println("Processors: " + (Runtime.getRuntime().availableProcessors() > 0));
        System.out.println("Heap available: " + (Runtime.getRuntime().maxMemory() > 0));
    }
}
