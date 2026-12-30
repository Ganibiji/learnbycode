import java.lang.reflect.Field;
import java.lang.reflect.InaccessibleObjectException;

public class Main {
    public static void main(String[] args) throws Exception {
        Field value = String.class.getDeclaredField("value");    // looking is allowed
        System.out.println("found private field of type " + value.getType().getSimpleName());
        try {
            // Strong encapsulation blocks access to JDK internals
            value.setAccessible(true);                           // using it is not
        } catch (InaccessibleObjectException e) {
            System.out.println("InaccessibleObjectException: java.lang is not opened to us");
        }
        Module base = String.class.getModule();
        System.out.println(base.getName() + " exports java.lang: " + base.isExported("java.lang"));
        System.out.println("opens java.lang to us: " + base.isOpen("java.lang", Main.class.getModule()));
        // To override (last resort): java --add-opens java.base/java.lang=ALL-UNNAMED Main
    }
}
