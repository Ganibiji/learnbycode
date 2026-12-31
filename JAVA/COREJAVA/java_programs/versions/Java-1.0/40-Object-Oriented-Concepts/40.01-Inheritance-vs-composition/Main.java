import java.util.*;

public class Main {
    static class InheritedCounter extends HashSet<String> {
        int added;
        // Inheritance depends on how the parent calls itself
        @Override public boolean add(String s) { added++; return super.add(s); }
        @Override public boolean addAll(Collection<? extends String> c) {
            added += c.size();
            return super.addAll(c);          // calls add() again internally
        }
    }

    // Composition only uses the public behaviour of the set
    static class ComposedCounter {
        private final Set<String> items = new HashSet<>();
        int added;
        void add(String s) { added++; items.add(s); }
        void addAll(Collection<String> c) { c.forEach(this::add); }
    }

    public static void main(String[] args) {
        InheritedCounter a = new InheritedCounter();
        a.addAll(List.of("x", "y", "z"));
        ComposedCounter b = new ComposedCounter();
        b.addAll(List.of("x", "y", "z"));
        System.out.println("inheritance counted " + a.added);
        System.out.println("composition counted " + b.added);
    }
}
