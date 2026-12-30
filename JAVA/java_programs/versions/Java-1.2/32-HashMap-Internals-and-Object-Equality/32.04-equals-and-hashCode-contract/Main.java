import java.util.*;

public class Main {
    static class OnlyEquals {
        final String id;
        OnlyEquals(String id) { this.id = id; }
        @Override public boolean equals(Object o) { return o instanceof OnlyEquals x && x.id.equals(id); }
        // hashCode NOT overridden: broken
    }

    static final class Proper {
        final String id;
        Proper(String id) { this.id = id; }
        @Override public boolean equals(Object o) { return o instanceof Proper x && x.id.equals(id); }
        @Override public int hashCode() { return id.hashCode(); }
    }

    public static void main(String[] args) {
        Set<Object> set = new HashSet<>();
        // Equal objects need equal hash codes to be found
        set.add(new OnlyEquals("1"));
        System.out.println("broken lookup finds it: " + set.contains(new OnlyEquals("1")));
        set.add(new Proper("1"));
        System.out.println("proper lookup finds it: " + set.contains(new Proper("1")));
    }
}
