public class Main {
    static class Resource implements AutoCloseable {
        private final String name;
        Resource(String name) { this.name = name; System.out.println("open " + name); }
        @Override
        public void close() { System.out.println("close " + name); }
    }

    public static void main(String[] args) {
        // Both are closed even if the body throws
        try (Resource connection = new Resource("connection");
             Resource statement = new Resource("statement")) {
            System.out.println("working");
        }
    }
}
