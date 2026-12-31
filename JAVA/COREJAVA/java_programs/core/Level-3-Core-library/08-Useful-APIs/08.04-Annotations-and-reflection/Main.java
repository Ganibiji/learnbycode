import java.lang.annotation.*;
import java.lang.reflect.Method;

public class Main {
    @Retention(RetentionPolicy.RUNTIME)
    @interface Info { String value(); }

    @Info("adds two numbers")
    static int add(int a, int b) { return a + b; }

    public static void main(String[] args) throws Exception {
        // Find the method, read its annotation and call it
        Method m = Main.class.getDeclaredMethod("add", int.class, int.class);
        System.out.println(m.getName() + ": " + m.getAnnotation(Info.class).value());
        System.out.println(m.invoke(null, 2, 3));
    }
}
