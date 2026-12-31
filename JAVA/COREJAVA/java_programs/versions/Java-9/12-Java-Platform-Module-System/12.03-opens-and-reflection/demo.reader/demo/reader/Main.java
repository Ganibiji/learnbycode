package demo.reader;

import java.lang.reflect.Field;
import java.lang.reflect.InaccessibleObjectException;

public class Main {
    // Tries to read a private field by reflection
    static void peek(Object target) throws Exception {
        Field field = target.getClass().getDeclaredField("secret");
        try {
            field.setAccessible(true);
            System.out.println(target.getClass().getSimpleName() + ": " + field.get(target));
        } catch (InaccessibleObjectException e) {
            System.out.println(target.getClass().getSimpleName() + ": access denied, package not opened");
        }
    }

    public static void main(String[] args) throws Exception {
        peek(new demo.model.open.Account());
        peek(new demo.model.closed.Vault());
    }
}
