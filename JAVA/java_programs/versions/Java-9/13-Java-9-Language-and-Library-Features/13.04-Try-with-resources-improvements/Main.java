public class Main {
    // Prints when it opens and closes
    static class Resource implements AutoCloseable {
        private final String name;
        Resource(String name) { this.name = name; System.out.println("open " + name); }
        @Override public void close() {
            System.out.println("close " + name);
            if (name.equals("faulty")) throw new IllegalStateException("close failed");
        }
    }

    public static void main(String[] args) {
        Resource a = new Resource("connection");
        Resource b = new Resource("statement");
        try (a; b) {                                   // closed in reverse order: b then a
            System.out.println("working");
        }

        // The body exception wins; the close exception is attached as suppressed
        try (Resource r = new Resource("faulty")) {
            throw new RuntimeException("body failed");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage() + ", suppressed: " + e.getSuppressed()[0].getMessage());
        }
    }
}
