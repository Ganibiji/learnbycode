import java.util.*;

public class Main {
    static class Repo<T> {
        private final Class<T> type;                  // keep the type as a value
        Repo(Class<T> type) { this.type = type; }
        T cast(Object o) { return type.cast(o); }
        // new T() and 'o instanceof T' are impossible
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void main(String[] args) {
        // Type arguments are erased at run time
        System.out.println(new ArrayList<String>().getClass() == new ArrayList<Integer>().getClass());

        List<String> strings = new ArrayList<>();
        List raw = strings;
        raw.add(42);                                   // heap pollution: allowed with a warning
        try {
            String s = strings.get(0);                 // the hidden cast fails here
        } catch (ClassCastException e) {
            System.out.println("ClassCastException at the point of use");
        }

        Repo<String> repo = new Repo<>(String.class);
        System.out.println(repo.cast("typed"));
    }
}
