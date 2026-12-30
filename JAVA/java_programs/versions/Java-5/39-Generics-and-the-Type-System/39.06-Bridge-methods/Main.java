import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    static class ByLength implements Comparator<String> {
        @Override public int compare(String a, String b) { return a.length() - b.length(); }
    }

    public static void main(String[] args) {
        // The compiler adds a bridge method
        Arrays.stream(ByLength.class.getDeclaredMethods())
                .sorted(Comparator.comparing(Method::isBridge))
                .forEach(m -> System.out.println(
                        m.getName() + "(" + m.getParameterTypes()[0].getSimpleName() + ",..) bridge=" + m.isBridge()));
    }
}
