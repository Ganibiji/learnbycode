public class Main {
    public static void main(String[] args) {
        // Every JDK class belongs to a named module
        System.out.println(String.class.getModule().getName());
        System.out.println(java.sql.Connection.class.getModule().getName());
        System.out.println("my module is named: " + Main.class.getModule().isNamed());

        // List what the java.sql module depends on
        Module sql = java.sql.Connection.class.getModule();
        sql.getDescriptor().requires().stream()
                .map(r -> r.name() + " " + r.modifiers())
                .sorted()
                .forEach(System.out::println);
    }
}
