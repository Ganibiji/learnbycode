public class Main {
    public static void main(String[] args) {
        // Loaders form a parent chain
        ClassLoader app = ClassLoader.getSystemClassLoader();
        System.out.println("application: " + app.getName());
        System.out.println("parent:      " + app.getParent().getName());
        System.out.println("grandparent: " + app.getParent().getParent() + " (bootstrap)");
        System.out.println("String's loader: " + String.class.getClassLoader());
        System.out.println("java.sql loader: " + java.sql.Connection.class.getClassLoader().getName());
    }
}
