import java.io.InputStream;

public class Main {
    public static class Plugin {
        static { System.out.println("Plugin initialised by " + Plugin.class.getClassLoader().getClass().getSimpleName()); }
    }

    // A loader that defines Plugin itself
    static class Isolating extends ClassLoader {
        Isolating() { super(Main.class.getClassLoader()); }

        @Override protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            if (!name.equals("Main$Plugin")) return super.loadClass(name, resolve);   // normal delegation
            try (InputStream in = Main.class.getResourceAsStream("Main$Plugin.class")) {
                byte[] bytes = in.readAllBytes();
                return defineClass(name, bytes, 0, bytes.length);
            } catch (Exception e) {
                throw new ClassNotFoundException(name, e);
            }
        }
    }

    public static void main(String[] args) throws Exception {
        // Two loaders give two different classes
        Class<?> a = Class.forName("Main$Plugin", true, new Isolating());
        Class<?> b = Class.forName("Main$Plugin", true, new Isolating());
        System.out.println("same name: " + a.getName().equals(b.getName()));
        System.out.println("same class: " + (a == b));
    }
}
